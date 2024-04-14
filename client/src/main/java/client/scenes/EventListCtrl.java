package client.scenes;

import client.components.EventComponent;
import client.components.LanguageBox;
import client.components.ProfileModal;
import client.utils.ConfigReader;
import client.utils.ServerUtils;
import client.utils.Translator;
import com.fasterxml.jackson.databind.ObjectMapper;
import commons.Debt;
import commons.Event;
import commons.Expense;
import commons.User;
import jakarta.inject.Inject;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.effect.Reflection;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Rectangle;
import javafx.stage.FileChooser;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.*;

public class EventListCtrl implements Initializable {
    private final ServerUtils server;
    private final MainCtrl mainCtrl;
    private final Translator translator;

    private final ConfigReader configReader;

    @FXML
    private Label headerLabel;
    @FXML
    private Label myEventsLabel;
    @FXML
    private VBox container;
    @FXML
    private Button backButton;
    @FXML
    private Button importButton;
    @FXML
    private ImageView profilePicture;
    @FXML
    private ComboBox<String> sortEventsComboBox;

    @FXML
    private AnchorPane languageBoxMarker;
    private LanguageBox languageBox;
    private static List<Event> allEvents = new LinkedList<>();

    @Inject
    public EventListCtrl(ServerUtils server, MainCtrl mainCtrl,
                           ConfigReader configReader, Translator translator) {
        this.server = server;
        this.mainCtrl = mainCtrl;
        this.configReader = configReader;
        this.translator = translator;
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        languageBox = new LanguageBox(mainCtrl, configReader);
        languageBoxMarker.getChildren().setAll(languageBox);

        headerLabel.textProperty().bind(
                translator.getBinding("eventList.headerLabel"));
        myEventsLabel.textProperty().bind(
                translator.getBinding("eventList.myEventsLabel"));
        backButton.textProperty().bind(
                translator.getBinding("eventList.backButton"));
        importButton.textProperty().bind(
                translator.getBinding("eventList.importButton"));

        // Add circular image mask to icon
        Rectangle mask = new Rectangle(profilePicture.getFitWidth(), profilePicture.getFitHeight());
        mask.setArcHeight(100);
        mask.setArcWidth(100);
        mask.setEffect(new Reflection());
        profilePicture.setClip(mask);

        // Remove event from list when deleted
        server.registerForMessage("/topic/deleteEvent", Event.class,
                e -> {
                    Platform.runLater(this::displayInViewList);
                });

        sortEventsComboBox.setItems(FXCollections.observableArrayList(
                "Title Ascending", "Title Descending",
                "Creation Date Ascending", "Creation Date Descending",
                "Last Activity Ascending", "Last Activity Descending"));

        for (Event event : server.getEvents()){
            allEvents.add(event);
        }
        displayInViewList();
    }

    public void eventSortHandler(){
        switch(sortEventsComboBox.getValue()){
            case "Title Ascending":
                sortTitleAscending();
                break;
            case "Title Descending":
                sortTitleDescending();
                break;
            case "Creation Date Ascending":
                sortCreationDateAscending();
                break;
            case "Creation Date Descending":
                sortCreationDateDescending();
                break;
            case "Last Activity Ascending":
                sortLastActivityAscending();
                break;
            case "Last Activity Descending":
                sortLastActivityDescending();
                break;
        }
    }

    private void sortLastActivityDescending() {
        allEvents.sort(Comparator.comparing(this::lastActivity));
        displayInViewList();
    }

    private void sortLastActivityAscending() {
        allEvents.sort(Comparator.comparing(this::lastActivity).reversed());
        displayInViewList();
    }

    private void sortCreationDateDescending() {
        allEvents.sort(Comparator.comparing(
                (Event event) -> event.getLastUpdated()).reversed());
        displayInViewList();
    }

    private void sortCreationDateAscending() {
        allEvents.sort(Comparator.comparing(
                (Event event) -> event.getLastUpdated()));
        displayInViewList();
    }

    private void sortTitleDescending() {
        allEvents.sort(Comparator.comparing(
                (Event event) -> event.getTitle()).reversed());
        displayInViewList();
    }

    private void sortTitleAscending() {
        allEvents.sort(Comparator.comparing((Event event) -> event.getTitle()));
        displayInViewList();
    }

    public void displayInViewList() {
        List<EventComponent> components = new LinkedList<>();
        for (Event event : allEvents) {
            components.add(new EventComponent(mainCtrl, server).setEvent(event));
        }

        container.getChildren().setAll(components);
    }

    public static void addEventToList(Event event){
        allEvents.addLast(event);
    }

    public void updateEventList(Event event){
        String inviteCode = event.getInviteCode();
        for (Event e : allEvents){
            if (e.getInviteCode().equals(inviteCode)){
                allEvents.remove(e);
                break;
            }
        }
        allEvents.addFirst(event);
    }


    private Date lastActivity(Event event){
        List<Date> dates = new ArrayList<>();
        dates.add(event.getLastUpdated());

        List<Expense> expenses = server.getExpenses(event.getId());
        for (Expense expense : expenses){
            dates.add(expense.getLastUpdated());
        }

        Date mostRecentDate = dates.getFirst();
        for (Date date : dates){
            if (date.after(mostRecentDate)){
                mostRecentDate = date;
            }
        }
        return mostRecentDate;
    }

    public void openProfile() {
        mainCtrl.createModal(new ProfileModal(mainCtrl, server, configReader));
    }

    public void back(){
        mainCtrl.showStartScreen();
    }

    public void importEvent(){
        FileChooser chooser = new FileChooser();
        chooser.setTitle(mainCtrl.getTranslator()
                .getBinding("eventList.import.fileChooser.title")
                .getValue());

        File defaultDirectory = new File(System.getProperty("user.dir"));
        chooser.setInitialDirectory(defaultDirectory);
        File selectedFile = chooser.showOpenDialog(mainCtrl.getPrimaryStage());

        ObjectMapper mapper = new ObjectMapper(); // does this count as using jackson directly?
        try {
            Event e = mapper.readValue(selectedFile, Event.class);

            // so what is this mess, you may ask
            // well, come and listen to my tale:
            // had to remove id's from the import json
            // otherwise there'd be problems trying to persist
            // detached entities. No problem so far
            // new issue: now need to persist transient entities
            // that's bad (this basically says that the payer
            // and debtor should refer to actual users but they
            // have null ids - which is bad).
            // So i go through all of them and set them
            // to the newly persisted user (that has an id! also, this isn't efficient)
            // of the same name (I assume names are unique,
            // but this is not implemented yet!)
            // TODO alongside throwing a runtime error, there should be some user alert
            List<Expense> expenses = e.getExpenses();
            e.resetExpenses();
            e = server.addEvent(e);

            for (Expense ex: expenses){
                Optional<User> u = e.findParticipantByName(ex.getPayer().getName());
                if (u.isPresent()) ex.setPayer(u.get());
                else {
                    server.deleteEvent(e);
                    throw new RuntimeException("invalid import");
                }

                for (Debt d: ex.getDebts()){
                    Optional<User> user = e.findParticipantByName(d.getUser().getName());
                    if (u.isPresent()) d.setUser(user.get());
                    else {
                        server.deleteEvent(e);
                        throw new RuntimeException("invalid import");
                    }
                }

                server.addExpense(e.getId(), ex);
            }

            displayInViewList();
        } catch (IOException e){
            System.out.println(e);
        }
    }
}
