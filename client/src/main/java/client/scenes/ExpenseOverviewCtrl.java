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
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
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
    private boolean isSplitEqualChecked;


    @Inject
    public ExpenseOverviewCtrl(ServerUtils server, MainCtrl mainCtrl) {
        this.server = server;
        this.mainCtrl = mainCtrl;
    }

    public void addExpense() {
        try {
            String expenseTitle = titleTextBox.getText();
            if (expenseTitle.isEmpty()) {
                newExpenseAlert("A Title is required!");
                return;
            }

            double expenseAmount;
            try {
                expenseAmount = Double.parseDouble(amountTextBox.getText());
                if (amountTextBox.getText().isEmpty()) {
                    newExpenseAlert("An amount is required!");
                    return;
                }
                if (expenseAmount < 0 ) {
                    newExpenseAlert("You cannot have a negative amount!");
                    return;
                }
            } catch (NumberFormatException e){
                newExpenseAlert("You have not filled in a valid amount!");
                return;
            }

            User payer = whoPaidComboBox.getValue();
            if (payer == null) {
                newExpenseAlert("Please select a payer!");
            }

            Expense newExpense = new Expense(expenseTitle, expenseAmount, payer);
            if (isSplitEqualChecked) {
                newExpense.setOwingParticipants(event.getUsers());
            }

            server.send("/app/" + event.getId() + "/expenses", newExpense);
            long eventId = event.getId();
            event.addExpense(newExpense);
            server.addExpense(eventId, newExpense);

            mainCtrl.showEventOverview(event);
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
        mainCtrl.showEventOverview(event);
    }

    public void splitEqualChecked() {
        isSplitEqualChecked = splitEqualBox.isSelected();
    }

    private void newExpenseAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error creating expense");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }


}
