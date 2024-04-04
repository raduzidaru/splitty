package client.scenes;

import client.components.EventComponent;
import client.utils.ServerUtils;
import commons.Event;
import commons.Expense;
import jakarta.inject.Inject;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;

import java.net.URL;
import java.util.*;

public class StartScreenCtrl implements Initializable {
    private final ServerUtils server;

    private final MainCtrl mainCtrl;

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

    private List<Event> recentlyViewed = new LinkedList<>();

    @Inject
    public StartScreenCtrl(ServerUtils server, MainCtrl mainCtrl){
        this.server = server;
        this.mainCtrl = mainCtrl;
    }

    public void createEvent(){
        try {
            String inputTitle = createEventInput.getText();
            if (inputTitle.isEmpty()){
                startScreenAlert("A Title is required!");
                return;
            }
            Event event = server.createEvent(inputTitle);
            recentlyViewed.addFirst(event);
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
            // TODO make changing the invite code not lead to duplicate entries
            // since the invite code is different, the condition is false
            // so the "duplicate" event doesn't get deleted
            // but all events still point to the same one because the change
            // is persisted to the db
            mainCtrl.showEventOverview(event);
            joinEventInput.setText("");
        } catch (Exception e){ //This needs to be changed to handle the 404 error
            e.printStackTrace();
        }
    }

    public void showAllEvents() {
        System.out.println("Show all events");
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        sortEventsComboBox.setItems(FXCollections.observableArrayList(
                "Title Ascending", "Title Descending",
                "Creation Date Ascending", "Creation Date Descending",
                "Last Activity Ascending", "Last Activity Descending"));
        displayInViewList();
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
                (Event event) -> event.getTitle()).reversed());
        displayInViewList();
    }

    private void sortTitleAscending() {
        recentlyViewed.sort(Comparator.comparing((Event event) -> event.getTitle()));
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
            components.add(new EventComponent(mainCtrl).setEvent(event));
        }
        container.getChildren().setAll(components);
    }

    private void startScreenAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public void setChildrenLanguage(Locale locale) {
        ResourceBundle bundle = ResourceBundle.getBundle("messages", locale);

        headerLabel.setText(bundle.getString("startScreen.headerLabel"));
        myEventsLabel.setText(bundle.getString("startScreen.myEventsLabel"));
        showAllEventsButton.setText(bundle.getString("startScreen.showAllEventsButton"));
        addEventLabel.setText(bundle.getString("startScreen.addEventLabel"));
        createEventLabel.setText(bundle.getString("startScreen.createEventLabel"));
        createEventInput.setPromptText(bundle.getString("startScreen.createEventInput"));
        createEventButton.setText(bundle.getString("startScreen.createEventButton"));
        joinEventLabel.setText(bundle.getString("startScreen.joinEventLabel"));
        joinEventInput.setPromptText(bundle.getString("startScreen.joinEventInput"));
        joinEventButton.setText(bundle.getString("startScreen.joinEventButton"));
    }

    public void translateToDutch(){
        mainCtrl.translateAll(new Locale("nl", "NL"));
    }

    public void translateToEnglish(){
        mainCtrl.translateAll(Locale.ENGLISH);
    }

}
