package client.scenes;

import client.components.EventComponent;
import client.components.LanguageBox;
import client.components.ProfileModal;
import client.utils.ConfigReader;
import client.utils.ServerUtils;
import client.utils.Translator;
import commons.Event;
import commons.Expense;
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

import java.net.URL;
import java.util.*;

public class StartScreenCtrl implements Initializable {
    private final ServerUtils server;
    private final MainCtrl mainCtrl;
    private final EventListCtrl eventListCtrl;
    private final Translator translator;

    private final ConfigReader configReader;

    @FXML
    private Label headerLabel;
    @FXML
    private Label myEventsLabel;
    @FXML
    private VBox container;
    @FXML
    private Button showAllEventsButton;
    @FXML
    private Label addEventLabel;
    @FXML
    private Label createEventLabel;
    @FXML
    private TextField createEventInput;
    @FXML
    private Button createEventButton;
    @FXML
    private Label joinEventLabel;
    @FXML
    private TextField joinEventInput;
    @FXML
    private Button joinEventButton;
    @FXML
    private ComboBox<String> sortEventsComboBox;
    @FXML
    private ImageView profilePicture;

    @FXML
    private AnchorPane languageBoxMarker;
    private LanguageBox languageBox;

    private final List<Event> recentlyViewed = new LinkedList<>();

    @Inject
    public StartScreenCtrl(ServerUtils server, MainCtrl mainCtrl,
                           ConfigReader configReader, Translator translator,
                           EventListCtrl eventListCtrl) {
        this.server = server;
        this.mainCtrl = mainCtrl;
        this.configReader = configReader;
        this.translator = translator;
        this.eventListCtrl = eventListCtrl;
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        languageBox = new LanguageBox(mainCtrl, configReader);
        languageBoxMarker.getChildren().setAll(languageBox);

        displayInViewList();

        headerLabel.textProperty().bind(
                translator.getBinding("startScreen.headerLabel"));
        myEventsLabel.textProperty().bind(
                translator.getBinding("startScreen.myEventsLabel"));
        showAllEventsButton.textProperty().bind(
                translator.getBinding("startScreen.showAllEventsButton"));
        addEventLabel.textProperty().bind(
                translator.getBinding("startScreen.addEventLabel"));
        createEventLabel.textProperty().bind(
                translator.getBinding("startScreen.createEventLabel"));
        createEventInput.promptTextProperty().bind(
                translator.getBinding("startScreen.createEventInput"));
        createEventButton.textProperty().bind(
                translator.getBinding("startScreen.createEventButton"));
        joinEventLabel.textProperty().bind(
                translator.getBinding("startScreen.joinEventLabel"));
        joinEventInput.promptTextProperty().bind(
                translator.getBinding("startScreen.joinEventInput"));
        joinEventButton.textProperty().bind(
                translator.getBinding("startScreen.joinEventButton"));

        // Add circular image mask to icon
        Rectangle mask = new Rectangle(profilePicture.getFitWidth(), profilePicture.getFitHeight());
        mask.setArcHeight(100);
        mask.setArcWidth(100);
        mask.setEffect(new Reflection());
        profilePicture.setClip(mask);

        sortEventsComboBox.setItems(FXCollections.observableArrayList(
                "Title Ascending", "Title Descending",
                "Creation Date Ascending", "Creation Date Descending",
                "Last Activity Ascending", "Last Activity Descending"));
        displayInViewList();

        // Remove event from list when delete
        server.registerForMessage("/topic/deleteEvent", Event.class,
                e -> {
                    Platform.runLater(() -> {
                        recentlyViewed.remove(e);
                        displayInViewList();
                    });
                });
    }

    public void createEvent(){
        try {
            String inputTitle = createEventInput.getText();
            if (inputTitle.isEmpty()){
                startScreenAlert(translator.translate("startScreen.error.label"));
                return;
            }
            Event event = server.createEvent(inputTitle);
            recentlyViewed.add(event);
            EventListCtrl.addEventToList(event);
            displayInViewList();
            mainCtrl.showEventOverview(event);
            createEventInput.setText("");
        } catch (Exception e){
            e.printStackTrace();
        }

    }

    public void joinEvent(){
        try {
            String inputCode = joinEventInput.getText();
            Event event = server.getEventByInviteCode(inputCode);

            // if event already exists,
            // don't duplicate it in the list, instead replace it
            for (Event e: recentlyViewed){
                if (event.equals(e)){
                    recentlyViewed.remove(e);
                    break;
                }
            }

            recentlyViewed.add(event);
            displayInViewList();
            mainCtrl.showEventOverview(event);
            joinEventInput.setText("");
        } catch (Exception e){ //This needs to be changed to handle the 404 error
            e.printStackTrace();
        }
    }

    public void showAllEvents() {
        if (mainCtrl.getIsAdmin()){
            System.out.println("Show all events");
            mainCtrl.showAllEvents();
        } else {
            startScreenAlert(translator.translate("startScreen.error.showAllEvents"));
        }
    }

    public void updateEventList(Event event){
        String inviteCode = event.getInviteCode();
        for (Event e : recentlyViewed){
            if (e.getInviteCode().equals(inviteCode)){
                recentlyViewed.remove(e);
                break;
            }
        }
        recentlyViewed.addFirst(event);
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
        recentlyViewed.sort(Comparator.comparing(this::lastActivity));
        displayInViewList();
    }

    private void sortLastActivityAscending() {
        recentlyViewed.sort(Comparator.comparing(this::lastActivity).reversed());
        displayInViewList();
    }

    private void sortCreationDateDescending() {
        recentlyViewed.sort(Comparator.comparing(
                (Event event) -> event.getLastUpdated()).reversed());
        displayInViewList();
    }

    private void sortCreationDateAscending() {
        recentlyViewed.sort(Comparator.comparing(
                (Event event) -> event.getLastUpdated()));
        displayInViewList();
    }

    private void sortTitleDescending() {
        recentlyViewed.sort(Comparator.comparing(
                (Event event) -> event.getTitle().toLowerCase()).reversed());
        displayInViewList();
    }

    private void sortTitleAscending() {
        recentlyViewed.sort(Comparator.comparing(
                (Event event) -> event.getTitle().toLowerCase()));
        displayInViewList();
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

    public void displayInViewList() {
        List<EventComponent> components = new LinkedList<>();
        for (Event event : this.recentlyViewed) {
            System.out.print(event.getTitle() + " ");
            components.add(new EventComponent(mainCtrl, server).setEvent(event));
        }
        container.getChildren().setAll(components);
    }

    private void startScreenAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(translator.translate("startScreen.error.header"));
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public void openProfile() {
        mainCtrl.createModal(new ProfileModal(mainCtrl, server, configReader));
    }
}
