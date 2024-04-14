package client.scenes;

import client.components.LanguageBox;
import client.components.ProfileModal;
import client.utils.ConfigReader;
import client.utils.ServerUtils;
import client.utils.Translator;
import commons.Event;
import commons.Expense;
import commons.User;
import jakarta.inject.Inject;
import javafx.application.Platform;
import javafx.css.PseudoClass;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.effect.Reflection;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Rectangle;

import java.net.URL;
import java.util.*;

public class EventOverviewCtrl implements Initializable {
    private final ServerUtils server;
    private final MainCtrl mainCtrl;
    private final ConfigReader configReader;
    private final Translator translator;

    private static final PseudoClass SELECTED_PSEUDO_CLASS =
            PseudoClass.getPseudoClass("selected");

    private Set<Long> initializedEvents;

    private Event event;
    private List<Expense> expenses;
    private List<User> users;

    @FXML
    private Button title;
    @FXML
    private HBox tabList;
    @FXML
    private Button participantsButton;
    @FXML
    private Button expensesButton;
    @FXML
    private Button statisticsButton;
    @FXML
    private AnchorPane embeddedView;
    @FXML
    private Button backButton;
    @FXML
    private Button editButton;
    @FXML
    private ImageView profilePicture;

    @FXML
    private AnchorPane languageBoxMarker;
    private LanguageBox languageBox;

    private EventParticipantsCtrl participantsCtrl;
    private AnchorPane participantsPane;

    private EventExpensesCtrl expensesCtrl;
    private AnchorPane expensesPane;

    private StatisticsCtrl statisticsCtrl;
    private AnchorPane statisticsPane;

    private StartScreenCtrl startScreenCtrl;
    private EventListCtrl eventListCtrl;

    @Inject
    public EventOverviewCtrl(ServerUtils server, MainCtrl mainCtrl,
                             StartScreenCtrl startScreenCtrl,
                             ConfigReader configReader,
                             Translator translator, EventListCtrl eventListCtrl) {
        this.startScreenCtrl = startScreenCtrl;
        this.server = server;
        this.mainCtrl = mainCtrl;
        this.configReader = configReader;
        this.translator = translator;
        this.eventListCtrl = eventListCtrl;
        this.initializedEvents = new HashSet<>();
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        var participants = mainCtrl.getLoader().loadPair(EventParticipantsCtrl.class,
                "client", "scenes", "EventParticipants.fxml");
        this.participantsCtrl = participants.getKey();
        this.participantsPane = (AnchorPane) participants.getValue();

        var expenses = mainCtrl.getLoader().loadPair(EventExpensesCtrl.class,
                "client", "scenes", "EventExpenses.fxml");
        this.expensesCtrl = expenses.getKey();
        this.expensesPane = (AnchorPane) expenses.getValue();

        var statistics = mainCtrl.getLoader().loadPair(StatisticsCtrl.class,
                "client", "scenes", "Statistics.fxml");
        this.statisticsCtrl = statistics.getKey();
        this.statisticsPane = (AnchorPane) statistics.getValue();

        languageBox = new LanguageBox(mainCtrl, configReader);
        languageBoxMarker.getChildren().setAll(languageBox);

        // Add circular image mask to icon
        Rectangle mask = new Rectangle(profilePicture.getFitWidth(), profilePicture.getFitHeight());
        mask.setArcHeight(100);
        mask.setArcWidth(100);
        mask.setEffect(new Reflection());
        profilePicture.setClip(mask);

        // Add language bindings
        participantsButton.textProperty().bind(
                translator.getBinding("eventParticipants.header"));
        expensesButton.textProperty().bind(translator.getBinding("eventExpenses.header"));
        statisticsButton.textProperty().bind(translator.getBinding("statistics.header"));
        backButton.textProperty().bind(translator.getBinding("common.back"));

        showParticipants();
    }

    public List<User> getUsers() {
        return users;
    }
    public void addUser(User u){
        users.add(u);
        event.addParticipant(u);
    }
    public void removeUser(User u) {
        users.remove(u);
        event.removeParticipant(u);
    }

    public void removeUserById(Long userId) {
        for (User u: users){
            if (u.getId().equals(userId)){
                users.remove(u);
                event.removeParticipant(u);
            }
        }

    }

    public Event getEvent() {
        return event;
    }

    public List<Expense> getExpenses() {
        return expenses;
    }

    public void addExpense(Expense e){
        expenses.add(e);
    }

    public void removeExpense(Expense e) {
        expenses.remove(e);
    }

    public void removeExpenseById(Long expenseId) {
        for (Expense e : expenses){
            if (e.getId().equals(expenseId)){
                removeExpense(e);
            }
        }
    }

    public void back(){
        try {
            startScreenCtrl.updateEventList(event);
            startScreenCtrl.displayInViewList();
            eventListCtrl.updateEventList(event);
            mainCtrl.showStartScreen();
            stop();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void updateUsers(User user){
        event.addParticipant(user);
    }

    public void showParticipants() {
        embeddedView.getChildren().setAll(participantsPane);

        for (Node node : tabList.getChildren()) {
            node.pseudoClassStateChanged(SELECTED_PSEUDO_CLASS, false);
        }
        participantsButton.pseudoClassStateChanged(SELECTED_PSEUDO_CLASS, true);
    }

    public void showExpenses() {
        embeddedView.getChildren().setAll(expensesPane);

        for (Node node : tabList.getChildren()) {
            node.pseudoClassStateChanged(SELECTED_PSEUDO_CLASS, false);
        }
        expensesButton.pseudoClassStateChanged(SELECTED_PSEUDO_CLASS, true);
    }

    public void showStatistics() {
        embeddedView.getChildren().setAll(statisticsPane);

        for (Node node : tabList.getChildren()) {
            node.pseudoClassStateChanged(SELECTED_PSEUDO_CLASS, false);
        }
        statisticsButton.pseudoClassStateChanged(SELECTED_PSEUDO_CLASS, true);
    }


    public void sendInvites(){
        try {
            mainCtrl.showInvitationScreen(event);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void getData(Event event){
        this.event = server.getEventById(event.getId());
        this.expenses = server.getExpenses(event.getId());
        this.users = server.getUsers(event.getId());
        title.setText(this.event.getTitle());
        participantsCtrl.loadContents();
        expensesCtrl.loadContents();
        statisticsCtrl.loadContents();
    }

    public void getDataTest(Event event){
        this.event = server.getEventById(event.getId());
        this.expenses = server.getExpenses(event.getId());
        this.users = server.getUsers(event.getId());
    }

    public void editTitle(){
        TextField textField = new TextField(title.getText());
        textField.setOnAction(e -> {
            try {
                if (textField.getText().isEmpty()) {
                    newEventAlert("eventOverview.error.titleRequired");
                    return;
                }
                title.setText(textField.getText());
                event.setTitle(title.getText());
            } catch (Exception ex){
                ex.printStackTrace();
            }
            VBox parent = (VBox) textField.getParent();
            parent.getChildren().remove(textField);
            parent.getChildren().add(title);
            server.editEventTitle(this.event.getId(), event);
        });
        VBox parent = (VBox) title.getParent();
        parent.getChildren().remove(title);
        parent.getChildren().add(textField);
        textField.requestFocus();
    }

    private void newEventAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(translator.translate("eventOverview.error.title"));
        alert.setHeaderText(null);
        alert.setContentText(translator.translate(message));
        alert.showAndWait();
    }

    public void setup(){
        if (!this.initializedEvents.contains(event.getId())) {
            expensesCtrl.expenseSetup();
            this.initializedEvents.add(event.getId());
        }
        server.registerEventForUpdates(event.getId(), e -> {
            Platform.runLater(() -> {
                event.setTitle(e.getTitle());
                title.setText(e.getTitle());
            });
        });
    }

    public void openProfile() {
        mainCtrl.createModal(new ProfileModal(mainCtrl, server, configReader));
    }

    public void stop(){
        server.stop();
    }

    public double getTotalAmount() {
        return statisticsCtrl.getTotalCostDouble();
    }
}
