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
        //TODO: will go back to all events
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
        //TODO: will open the Add/Edit Participant scene
    }

    public void getData(Event event){
        this.event = server.getEventById(1L);//TODO: change to event.getId()
                                            // when we have starter screen
        title.setText(this.event.getTitle());
        participants.getItems().addAll(this.event.getUsers());
        this.expenseList = server.getExpenses(1L);
        expenses.getItems().addAll(this.expenseList);
    }
}
