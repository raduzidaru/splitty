package client.scenes;

import client.utils.ServerUtils;
import commons.Event;
import commons.Expense;
import commons.User;
import jakarta.inject.Inject;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.net.URL;
import java.util.ResourceBundle;
import java.util.Set;

public class ExpenseOverviewCtrl implements Initializable{
    private final ServerUtils server;
    private final MainCtrl mainCtrl;

    @FXML
    private ComboBox<User> whoPaidComboBox;

    @FXML
    private Button addButton;

    @FXML
    private TextField titleTextBox;

    @FXML
    private TextField amountTextBox;

    @FXML
    private Button abortButton;

    @FXML
    private Button splitEqualButton;

    @FXML
    private CheckBox splitEqualBox;
    private Event event;


    @Inject
    public ExpenseOverviewCtrl(ServerUtils server, MainCtrl mainCtrl) {
        this.server = server;
        this.mainCtrl = mainCtrl;
    }

    public void addExpense() {
        try {
            String expenseTitle = titleTextBox.getText();
            double expenseAmount = Double.parseDouble(amountTextBox.getText());
            User payer = whoPaidComboBox.getValue();
            Expense newExpense = new Expense(expenseTitle, expenseAmount, payer);


            long eventId = event.getId();
            event.addExpense(newExpense);
            server.addExpense(eventId, newExpense);

            mainCtrl.showEventOverview();
        } catch (Exception e){
            e.printStackTrace();
        }
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        whoPaidComboBox.setItems(FXCollections.observableArrayList());
    }

    public void setEventData(Event event) {
        this.event = event;
        populateWhoPaidComboBox();
    }

    private void populateWhoPaidComboBox() {
        if (event != null) {
            Set<User> users = event.getUsers();
            ObservableList<User> userList = FXCollections.observableArrayList(users);
            whoPaidComboBox.setItems(userList);
        }
    }

    public void abortButtonClicked() {
        mainCtrl.showEventOverview();
    }


}
