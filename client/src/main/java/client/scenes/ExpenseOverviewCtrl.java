package client.scenes;

import client.utils.ServerUtils;
import client.utils.Translator;
import commons.Debt;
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
    private final Translator translator;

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
    public ExpenseOverviewCtrl(
            ServerUtils server,
            MainCtrl mainCtrl,
            EventOverviewCtrl eventCtrl,
            Translator translator
    ) {
        this.server = server;
        this.mainCtrl = mainCtrl;
        this.eventCtrl = eventCtrl;
        this.translator = translator;
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        whoPaidComboBox.setItems(FXCollections.observableArrayList());

        whoPaidComboBox.promptTextProperty().bind(
                translator.getBinding("expenseOverview.whoPaid.comboBox.prompt"));
        abortButton.textProperty().bind(
                translator.getBinding("common.cancel"));
        splitEqualBox.textProperty().bind(
                translator.getBinding("expenseOverview.howToSplit.splitEqual"));
        titleTextBox.promptTextProperty().bind(
                translator.getBinding("expenseOverview.title.textField.prompt"));
        amountTextBox.promptTextProperty().bind(
                translator.getBinding("expenseOverview.amount.textField.prompt"));
        whoPaidLabel.textProperty().bind(
                translator.getBinding("expenseOverview.whoPaid"));
        whatForLabel.textProperty().bind(
                translator.getBinding("expenseOverview.whatFor"));
        howMuchLabel.textProperty().bind(
                translator.getBinding("expenseOverview.howMuch"));
        howToSplitLabel.textProperty().bind(
                translator.getBinding("expenseOverview.howToSplit"));
    }

    public void addExpense() {
        try {
            String expenseTitle = titleTextBox.getText();
            if (expenseTitle.isEmpty()) {
                newExpenseAlert("expenseOverview.error.titleRequired");
                return;
            }

            double expenseAmount;
            try {
                expenseAmount = Double.parseDouble(amountTextBox.getText());
                if (amountTextBox.getText().isEmpty()) {
                    newExpenseAlert("expenseOverview.error.amountRequired");
                    return;
                }
                if (expenseAmount < 0 ) {
                    newExpenseAlert("expenseOverview.error.negativeAmount");
                    return;
                }
            } catch (NumberFormatException e){
                newExpenseAlert("expenseOverview.error.invalidAmount");
                return;
            }

            User payer = whoPaidComboBox.getValue();
            if (payer == null) {
                newExpenseAlert("expenseOverview.error.noPayerSelected");
                return;
            }

            if (event != null && expense != null) {
                editExpense(expenseTitle, expenseAmount, payer);
            } else {
                createNewExpense(expenseTitle, expenseAmount, payer);
            }
        } catch (Exception e){
            e.printStackTrace();
        }
    }

    public void createNewExpense(String expenseTitle, double expenseAmount, User payer) {
        // Creating new expense
        Expense newExpense = new Expense(expenseTitle, expenseAmount, payer, event);
        if (isSplitEqualChecked) {
            newExpense.setOwingUsers(event.getUsers());
            for (Debt debt: newExpense.getDebts()) {
                if (debt.getUser().equals(payer)) {
                    debt.setPaid(true);
                    break;
                }
            }
        }
        server.send("/app/" + event.getId() + "/expenses", newExpense);
//        eventCtrl.addExpense(newExpense);
        mainCtrl.showEventOverview(event);
    }

    public void editExpense(String expenseTitle, double expenseAmount, User payer) {
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle(translator.translate("expenseOverview.confirm.title"));
        confirm.setContentText(translator.translate("expenseOverview.confirm.content"));
        Optional<ButtonType> confirmButton = confirm.showAndWait();

        if (confirmButton.isPresent() && confirmButton.get() == ButtonType.OK) {
            // Editing existing expense
            expense.setTitle(expenseTitle);
            expense.setAmount(expenseAmount);
            expense.setPayer(payer);
            if (isSplitEqualChecked) {
                expense.setOwingUsers(event.getUsers());
                for (Debt debt: expense.getDebts()) {
                    debt.setPaid(debt.getUser().equals(payer));
                }
            } else {
                expense.setOwingUsers(Collections.emptyList());
            }
            expense.setLastUpdated(new Date());
            server.editExpense(event.getId(), expense.getId(), expense);
            mainCtrl.showEventOverview(event);
        } else {
            mainCtrl.showExpenseDetails(expense);
        }
    }

    public void setEventData(Event event, Expense expense) {
        this.event = event;
        populateWhoPaidComboBox();

        if (expense != null) {
            addButton.textProperty().bind(
                    translator.getBinding("common.edit"));
            addEditExpenseLabel.textProperty().bind(
                    translator.getBinding("expenseOverview.editExpense"));

            titleTextBox.setText(expense.getTitle());
            amountTextBox.setText(String.valueOf(expense.getAmount()));
            whoPaidComboBox.setValue(expense.getPayer());
//            if (expense.getDebts() != null
//                    && !expense.getDebts().isEmpty()) {
//                splitEqualBox.setSelected(true);
                isSplitEqualChecked = true;
//            } else {
//                splitEqualBox.setSelected(false);
//                isSplitEqualChecked = false;
//            }

            this.expense = expense;
        } else {
            addButton.textProperty().bind(
                    translator.getBinding("common.add"));
            addEditExpenseLabel.textProperty().bind(
                    translator.getBinding("expenseOverview.addExpense"));

            titleTextBox.setText("");
            amountTextBox.setText("");
            whoPaidComboBox.setValue(null);
//            splitEqualBox.setSelected(true);
            isSplitEqualChecked = true;
            this.expense = null;
        }
    }

    private void populateWhoPaidComboBox() {
        if (event != null) {
            List<User> users = event.getUsers();
            ObservableList<User> userList = FXCollections.observableArrayList(users);
            whoPaidComboBox.setItems(userList);
        }
    }

    public void abortButtonClicked() {
        if (expense != null) {
            mainCtrl.showExpenseDetails(expense);
        } else {
            mainCtrl.showEventOverview(event);
        }
    }

    public void splitEqualChecked() {
        isSplitEqualChecked = splitEqualBox.isSelected();
    }

    private void newExpenseAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(translator.translate("expenseOverview.error.title"));
        alert.setHeaderText(null);
        alert.setContentText(translator.translate(message));
        alert.showAndWait();
    }
}
