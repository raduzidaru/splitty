package client.scenes;

import client.utils.ServerUtils;
import commons.Event;
import commons.Expense;
import commons.User;
import jakarta.inject.Inject;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class EventOverviewCtrl implements Initializable {
    private final ServerUtils server;
    private final MainCtrl mainCtrl;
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
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
    }

    public void back(){
        try {
            mainCtrl.showStartScreen();
        } catch (Exception e) {
            e.printStackTrace();
        }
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

    public void setup(){
        server.registerForMessage("/topic/" + event.getId() + "/expenses", Expense.class, e ->{
            expenses.getItems().add(e);
        });
    }
}
