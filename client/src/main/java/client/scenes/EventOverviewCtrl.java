package client.scenes;

import client.utils.ServerUtils;
import commons.Event;
import commons.Expense;
import commons.User;
import jakarta.inject.Inject;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.AnchorPane;

import java.net.URL;
import java.util.*;

public class EventOverviewCtrl implements Initializable {
    private final ServerUtils server;
    private final MainCtrl mainCtrl;
    private Set<Long> initializedEvents;
    @FXML
    private Event event;
    @FXML
    private List<Expense> expenseList;
    @FXML
    private Label title;
    @FXML
    private ListView<User> participants;
    @FXML
    private ListView<Expense> expenses;


    @Inject
    public EventOverviewCtrl(ServerUtils server, MainCtrl mainCtrl) {
        this.server = server;
        this.mainCtrl = mainCtrl;
        this.initializedEvents = new HashSet<>();
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        expenses.setOnMouseClicked(event -> {
            if (event.getButton() == MouseButton.PRIMARY && event.getClickCount() == 2) {
                Expense selectedExpense = expenses.getSelectionModel().getSelectedItem();

                editExpense(selectedExpense);

            }
        });
        title.setOnMouseClicked(event1 -> {
            if (event1.getButton() == MouseButton.PRIMARY && event1.getClickCount() == 2) {
                editTitle();
            }
        });
    }

    public void back(){
        try {
            mainCtrl.showStartScreen();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void sendInvites(){
        try {
            mainCtrl.showInvitationScreen(event);
        } catch (Exception e) {
            e.printStackTrace();
        }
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
        participants.getItems().clear();
        participants.getItems().addAll(this.event.getUsers());
        this.expenseList = server.getExpenses(event.getId());
        expenses.getItems().clear();
        expenses.getItems().addAll(this.expenseList);
    }

    public void editTitle(){
        TextField textField = new TextField(title.getText());
        textField.setOnAction(e -> {
            try {
                if (textField.getText().isEmpty()) {
                    newEventAlert("A Title is required!");
                    return;
                }
                title.setText(textField.getText());
            } catch (Exception ex){
                ex.printStackTrace();
            }
            AnchorPane parent = (AnchorPane) textField.getParent();
            parent.getChildren().remove(textField);
            parent.getChildren().add(title);
            server.editEventTitle(this.event.getId(), title.getText());
        });
        AnchorPane parent = (AnchorPane) title.getParent();
        parent.getChildren().remove(title);
        parent.getChildren().add(textField);
        textField.requestFocus();
    }

    private void newEventAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error regarding event");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public void setup(){
        if (!this.initializedEvents.contains(event.getId())) {
            server.registerForMessage("/topic/" + event.getId() + "/expenses", Expense.class, e -> {
                Platform.runLater(() -> {
                    if (!expenses.getItems().contains(e)) {
                        expenses.getItems().add(e);
                    }
                });
            });
            this.initializedEvents.add(event.getId());
        }
    }
}
