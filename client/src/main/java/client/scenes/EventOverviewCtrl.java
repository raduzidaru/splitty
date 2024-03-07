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
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

import java.net.URL;
import java.util.ResourceBundle;
import java.util.Set;

public class EventOverviewCtrl implements Initializable {
    private final ServerUtils server;
    private final MainCtrl mainCtrl;
    @FXML
    private Event event;
    @FXML
    private Label title;
    @FXML
    private ListView<Set<User>> participants;
    @FXML
    private ListView<Set<Expense>> expenses;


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
        //TODO: will open the Add Expenses scene
    }

}
