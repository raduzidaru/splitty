package client.scenes;

import client.utils.ServerUtils;
import commons.Expense;
import jakarta.inject.Inject;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;

import java.net.URL;
import java.text.DecimalFormat;
import java.util.Optional;
import java.util.ResourceBundle;

public class ExpenseDetailsCtrl implements Initializable {

    private final ServerUtils server;
    private final MainCtrl mainCtrl;
    private final EventOverviewCtrl eventCtrl;

    @FXML
    private Label eventName;

    @FXML
    private Label payerUser;

    @FXML
    private Label expenseTitle;

    @FXML
    private Label expenseAmount;

    @FXML
    private Button backButton;

    @FXML
    private Button editExpenseButton;

    @FXML
    private Label wayOfSplit;

    private Expense expense;
    private final DecimalFormat df = new DecimalFormat("0.00");



    @Inject
    public ExpenseDetailsCtrl(ServerUtils server,
                              MainCtrl mainCtrl,
                              EventOverviewCtrl eventCtrl) {
        this.server = server;
        this.mainCtrl = mainCtrl;
        this.eventCtrl = eventCtrl;
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
    }

    public void setData(Expense expense) {
        this.expense = expense;
        eventName.setText(expense.getEvent().getTitle());
        payerUser.setText(expense.getPayer().getName());
        expenseTitle.setText(expense.getTitle());
        expenseAmount.setText(df.format(expense.getAmount()) + " EUR");
        if (expense.getDebts().isEmpty()) {
            wayOfSplit.setText("No users are set to pay for this expense");
        } else {
            wayOfSplit.setText("Equally between everybody");
        }
    }

    public void goBack() {
        mainCtrl.showEventOverview(expense.getEvent());
    }

    public void editExpenseButton() {
        mainCtrl.showExpenseOverviewWithData(expense.getEvent(), expense);
    }

    public void deleteExpense() {
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Confirm deletion");
        confirm.setContentText("Are you sure you want to delete this expense?");
        Optional<ButtonType> confirmButton = confirm.showAndWait();

        if (confirmButton.isPresent() && confirmButton.get() == ButtonType.OK) {

            server.send("/app/" + eventCtrl.getEvent().getId() + "/deleteExpense",expense.getId());
            mainCtrl.showEventOverview(eventCtrl.getEvent());
        } else {
            mainCtrl.showExpenseDetails(expense);
        }
    }
}
