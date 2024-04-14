package client.scenes;

import client.components.ExpenseComponent;
import client.utils.ServerUtils;
import client.utils.Translator;
import commons.Event;
import commons.Expense;
import jakarta.inject.Inject;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

import java.net.URL;
import java.util.LinkedList;
import java.util.List;
import java.util.ResourceBundle;
import java.util.Iterator;

public class EventExpensesCtrl implements Initializable {
    private final ServerUtils server;
    private final MainCtrl mainCtrl;
    private final EventOverviewCtrl eventCtrl;
    private final Translator translator;

    @FXML
    private VBox container;
    @FXML
    private Button addExpenseButton;
    @FXML
    private TextField searchBar;

    @Inject
    public EventExpensesCtrl(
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
    public void initialize(URL url, ResourceBundle resources) {
        addExpenseButton.textProperty().bind(
                translator.getBinding("eventExpenses.addExpenseButton"));
        searchBar.promptTextProperty().bind(
                translator.getBinding("common.searchBar.prompt"));
    }

    public Event getEvent() {
        return eventCtrl.getEvent();
    }

    public List<Expense> getExpenses() {
        return eventCtrl.getExpenses();
    }

    public void addExpense(){
        try {
            mainCtrl.showExpenseOverview(getEvent());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void editExpense(Expense expense){
        try {
            mainCtrl.showExpenseOverviewWithData(getEvent(), expense);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void loadContents() {
        LinkedList<ExpenseComponent> expenses = new LinkedList<>();
        for (Expense expense : getExpenses()) {
            ExpenseComponent item = new ExpenseComponent();
            item.setExpense(mainCtrl, expense);
            expenses.add(item);
        }
        container.getChildren().setAll(expenses);
    }

    public void showExpenseDetails(Expense expense) {
        mainCtrl.showExpenseDetails(expense);
    }

    public void expenseSetup() {
        server.registerForMessage("/topic/" + this.getEvent().getId() + "/expenses", Expense.class,
                e -> {
                Platform.runLater(() -> {
                    if (!this.getExpenses().contains(e)) {
                        ExpenseComponent item = new ExpenseComponent();
                        item.setExpense(mainCtrl, e);
                        container.getChildren().add(item);
                        this.eventCtrl.addExpense(e);
                    }
                });
            });
        server.registerForMessage("/topic/" + this.getEvent().getId() + "/deleteExpense",
                Expense.class,
                e -> {
                    Platform.runLater(() -> {
                        Iterator<Node> iterator = container.getChildren().iterator();
                        while (iterator.hasNext()) {
                            Node node = iterator.next();
                            ExpenseComponent expenseComponent = (ExpenseComponent) node;
                            if (expenseComponent.getExpense().equals(e)) {
                                iterator.remove();
                                break;
                            }
                        }
                        this.eventCtrl.removeExpense(e);
                    });
                });
        server.registerForMessage("/topic/" + this.getEvent().getId() + "/expenseEdit",
                Expense.class,
                e -> {
                    Platform.runLater(() -> {
                        Iterator<Node> iterator = container.getChildren().iterator();
                        while (iterator.hasNext()) {
                            Node node = iterator.next();
                            ExpenseComponent expenseComponent = (ExpenseComponent) node;
                            if (expenseComponent.getExpense().getId().equals(e.getId())) {
                                iterator.remove();
                            }
                        }
                        ExpenseComponent item = new ExpenseComponent();
                        item.setExpense(mainCtrl, e);
                        container.getChildren().add(item);
                        eventCtrl.removeExpenseById(e.getId());
                        eventCtrl.addExpense(e);
                    });


                });
    }
}
