package client.scenes;

import client.components.ExpenseComponent;
import client.utils.ServerUtils;
import client.utils.Translator;
import commons.Expense;
import jakarta.inject.Inject;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.control.*;

import java.net.URL;
import java.text.DecimalFormat;
import java.util.Iterator;
import java.util.Optional;
import java.util.ResourceBundle;

public class ExpenseDetailsCtrl implements Initializable {

    private final ServerUtils server;
    private final MainCtrl mainCtrl;
    private final EventOverviewCtrl eventCtrl;
    private final Translator translator;

    @FXML
    private Label eventName;
    @FXML
    private Label payerUser;
    @FXML
    private Label expenseTitle;
    @FXML
    private Label expenseAmount;
    @FXML
    private Label wayOfSplit;

    @FXML
    private Label headerLabel;
    @FXML
    private Label eventLabel;
    @FXML
    private Label payerLabel;
    @FXML
    private Label expenseLabel;
    @FXML
    private Label amountLabel;
    @FXML
    private Label wayOfSplitLabel;
    @FXML
    private Button backButton;
    @FXML
    private Button editButton;
    @FXML
    private Button deleteButton;


    private Expense expense;
    private final DecimalFormat df = new DecimalFormat("0.00");



    @Inject
    public ExpenseDetailsCtrl(ServerUtils server,
                              MainCtrl mainCtrl,
                              EventOverviewCtrl eventCtrl,
                              Translator translator) {
        this.server = server;
        this.mainCtrl = mainCtrl;
        this.eventCtrl = eventCtrl;
        this.translator = translator;
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        headerLabel.textProperty().bind(
                translator.getBinding("expenseDetails.header"));
        eventLabel.textProperty().bind(
                translator.getBinding("expenseDetails.event"));
        payerLabel.textProperty().bind(
                translator.getBinding("expenseDetails.payer"));
        expenseLabel.textProperty().bind(
                translator.getBinding("expenseDetails.expense"));
        amountLabel.textProperty().bind(
                translator.getBinding("expenseDetails.amount"));
        wayOfSplitLabel.textProperty().bind(
                translator.getBinding("expenseDetails.wayOfSplit"));
        backButton.textProperty().bind(
                translator.getBinding("common.back"));
        editButton.textProperty().bind(
                translator.getBinding("common.edit"));
        deleteButton.textProperty().bind(
                translator.getBinding("common.delete"));
    }

    public void setData(Expense expense) {
        this.expense = expense;
        eventName.setText(eventCtrl.getEvent().getTitle());
        payerUser.setText(expense.getPayer().getName());
        expenseTitle.setText(expense.getTitle());
        expenseAmount.setText(df.format(expense.getAmount()) + " EUR");
        if (expense.getDebts().isEmpty()) {
            wayOfSplit.textProperty().bind(
                    translator.getBinding("expenseDetails.wayOfSplit.noOne"));
        } else {
            wayOfSplit.textProperty().bind(
                    translator.getBinding("expenseDetails.wayOfSplit.equalSplit"));
        }
    }

    public void goBack() {
        mainCtrl.showEventOverview(eventCtrl.getEvent());
    }

    public void editExpenseButton() {
        mainCtrl.showExpenseOverviewWithData(eventCtrl.getEvent(), expense);
    }

    public void deleteExpense() {
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle(translator.translate("expenseDetails.delete.title"));
        confirm.setContentText(translator.translate("expenseDetails.delete.content"));
        Optional<ButtonType> confirmButton = confirm.showAndWait();

        if (confirmButton.isPresent() && confirmButton.get() == ButtonType.OK) {

            server.send("/app/" + eventCtrl.getEvent().getId() + "/deleteExpense",expense.getId());
            mainCtrl.showEventOverview(eventCtrl.getEvent());
        } else {
            mainCtrl.showExpenseDetails(expense);
        }
    }

    public void setup(){
        server.registerForMessage("/topic/" + eventCtrl.getEvent().getId() + "/expenseEdit",
                Expense.class,
                e -> {
                    Platform.runLater(() -> {
                        setData(e);
                    });
                });
    }
}
