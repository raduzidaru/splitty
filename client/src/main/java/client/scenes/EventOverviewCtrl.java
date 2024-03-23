package client.scenes;

import client.utils.ServerUtils;
import commons.Event;
import commons.Expense;
import jakarta.inject.Inject;
import javafx.css.PseudoClass;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;

import java.net.URL;
import java.util.ResourceBundle;

public class EventOverviewCtrl implements Initializable {
    private final ServerUtils server;
    private final MainCtrl mainCtrl;

    private static final PseudoClass SELECTED_PSEUDO_CLASS =
            PseudoClass.getPseudoClass("selected");

    private Event event;

    @FXML
    private Label title;
    @FXML
    private HBox tabList;
    @FXML
    private Button participantsButton;
    @FXML
    private Button expensesButton;
    @FXML
    private AnchorPane embeddedView;

    private EventParticipantsCtrl participantsCtrl;
    private AnchorPane participantsPane;

    private EventExpensesCtrl expensesCtrl;
    private AnchorPane expensesPane;

    @Inject
    public EventOverviewCtrl(ServerUtils server, MainCtrl mainCtrl) {
        this.server = server;
        this.mainCtrl = mainCtrl;
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
//        expenses.setOnMouseClicked(event -> {
//            if (event.getButton() == MouseButton.PRIMARY && event.getClickCount() == 2) {
//                Expense selectedExpense = expenses.getSelectionModel().getSelectedItem();
//
//                editExpense(selectedExpense);
//
//            }
//        });
        var participants = mainCtrl.getLoader().loadPair(EventParticipantsCtrl.class,
                "client", "scenes", "EventParticipants.fxml");
        this.participantsCtrl = participants.getKey();
        this.participantsPane = (AnchorPane) participants.getValue();

        var expenses = mainCtrl.getLoader().loadPair(EventExpensesCtrl.class,
                "client", "scenes", "EventExpenses.fxml");
        this.expensesCtrl = expenses.getKey();
        this.expensesPane = (AnchorPane) expenses.getValue();

        showParticipants();
    }

    public Event getEvent() {
        return event;
    }

    public void back(){
        try {
            mainCtrl.showStartScreen();
        } catch (Exception e) {
            e.printStackTrace();
        }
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


    public void sendInvites(){
        //TODO: will open the invitation screen
    }
    public void addExpense(){
        try {
            mainCtrl.showExpenseOverview(event);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void editExpense(Expense expense){
        try {
            mainCtrl.showExpenseOverviewWithData(event, expense);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void addParticipant(){
        try {
            mainCtrl.showContactDetails(event);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void getData(Event event){
        this.event = server.getEventById(event.getId());
        title.setText(this.event.getTitle());
        participantsCtrl.loadContents();
        expensesCtrl.loadContents();
//        participants.getItems().clear();
//        participants.getItems().addAll(this.event.getUsers());
//        this.expenseList = server.getExpenses(event.getId());
//        expenses.getItems().clear();
//        expenses.getItems().addAll(this.expenseList);
    }
}
