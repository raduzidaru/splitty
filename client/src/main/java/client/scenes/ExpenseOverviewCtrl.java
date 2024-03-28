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
import javafx.scene.control.*;

import java.net.URL;
import java.util.*;

public class ExpenseOverviewCtrl implements Initializable{
    private final ServerUtils server;
    private final MainCtrl mainCtrl;
    private final EventOverviewCtrl eventCtrl;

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
    private Label addEditExpenseLabel;

    @FXML
    private Label whoPaidLabel;

    @FXML
    private Label whatForLabel;

    @FXML
    private Label howMuchLabel;

    @FXML
    private Label howToSplitLabel;

    @FXML
    private CheckBox splitEqualBox;
    private Event event;
    private boolean isSplitEqualChecked;
    private Expense expense;


    @Inject
    public ExpenseOverviewCtrl(ServerUtils server, MainCtrl mainCtrl, EventOverviewCtrl eventCtrl) {
        this.server = server;
        this.mainCtrl = mainCtrl;
        this.eventCtrl = eventCtrl;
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
                return;
            }

            if (event != null && expense != null) {
                editExpense(expenseTitle, expenseAmount, payer);
            } else {
                createNewExpense(expenseTitle, expenseAmount, payer);
            }
            mainCtrl.showEventOverview(event);
        } catch (Exception e){
            e.printStackTrace();
        }
    }

    public void createNewExpense(String expenseTitle, double expenseAmount, User payer) {
        // Creating new expense
        Expense newExpense = new Expense(expenseTitle, expenseAmount, payer);
        if (isSplitEqualChecked) {
            newExpense.setOwingParticipants(event.getUsers());
        }
        newExpense.setEvent(event);
        server.send("/app/" + event.getId() + "/expenses", newExpense);
        eventCtrl.addExpense(newExpense);
    }

    public void editExpense(String expenseTitle, double expenseAmount, User payer) {
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Confirm changes");
        confirm.setContentText("Are you sure you want to edit this expense?");
        Optional<ButtonType> confirmButton = confirm.showAndWait();

        if (confirmButton.isPresent() && confirmButton.get() == ButtonType.OK) {
            // Editing existing expense
            expense.setTitle(expenseTitle);
            expense.setAmount(expenseAmount);
            expense.setPayer(payer);
            expense.setOwingParticipants(isSplitEqualChecked ?
                    event.getUsers() : Collections.emptySet());
            server.editExpense(event.getId(), expense.getId(), expense);
        } else {
            mainCtrl.showEventOverview(event);
        }
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        whoPaidComboBox.setItems(FXCollections.observableArrayList());
    }

    public void setEventData(Event event, Expense expense) {
        this.event = event;
        populateWhoPaidComboBox();

        if (expense != null) {
            titleTextBox.setText(expense.getTitle());
            amountTextBox.setText(String.valueOf(expense.getAmount()));
            whoPaidComboBox.setValue(expense.getPayer());
            if (expense.getOwingParticipants() != null
                    && !expense.getOwingParticipants().isEmpty()) {
                splitEqualBox.setSelected(true);
                isSplitEqualChecked = true;
            } else {
                splitEqualBox.setSelected(false);
                isSplitEqualChecked = false;
            }

            this.expense = expense;
        } else {
            titleTextBox.setText("");
            amountTextBox.setText("");
            whoPaidComboBox.setValue(null);
            splitEqualBox.setSelected(false);
            isSplitEqualChecked = false;
            this.expense = null;
        }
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

    public void translatePageToDutch() {
        ResourceBundle bundle = ResourceBundle.getBundle("messages", new Locale("nl", "NL"));

        whoPaidComboBox.setPromptText(bundle.getString("expense.who.paid.combobox.prompt"));
        addButton.setText(bundle.getString("expense.add.button.text"));
        abortButton.setText(bundle.getString("expense.cancel.button.text"));
        splitEqualBox.setText(bundle.getString("expense.split.equal.checkbox.text"));
        titleTextBox.setPromptText(bundle.getString("expense.title.textfield.prompt"));
        amountTextBox.setPromptText(bundle.getString("expense.amount.textfield.prompt"));
        addEditExpenseLabel.setText(bundle.getString("expense.add.edit.label"));
        whoPaidLabel.setText(bundle.getString("expense.who.paid.label"));
        whatForLabel.setText(bundle.getString("expense.what.for.label"));
        howMuchLabel.setText(bundle.getString("expense.how.much.label"));
        howToSplitLabel.setText(bundle.getString("expense.how.to.split.label"));

    }

}
