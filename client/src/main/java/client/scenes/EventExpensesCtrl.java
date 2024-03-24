package client.scenes;

import client.components.ParticipantComponent;
import client.utils.ServerUtils;
import commons.Event;
import commons.Expense;
import commons.User;
import jakarta.inject.Inject;
import javafx.fxml.FXML;
import javafx.scene.layout.VBox;

import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

public class EventExpensesCtrl {
    private final ServerUtils server;
    private final MainCtrl mainCtrl;
    private final EventOverviewCtrl eventCtrl;

    @FXML
    private VBox container;

    @Inject
    public EventExpensesCtrl(ServerUtils server, MainCtrl mainCtrl, EventOverviewCtrl eventCtrl) {
        this.server = server;
        this.mainCtrl = mainCtrl;
        this.eventCtrl = eventCtrl;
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
        LinkedList<ParticipantComponent> expenses = new LinkedList<>();
        for (Expense expense : getExpenses()) {
            ParticipantComponent item = new ParticipantComponent();
            item.setPrimaryText(expense.getTitle());
            item.setSecondaryText("Paid by " + expense.getPayer().getName());
            item.setValue(expense.getAmount());
            expenses.add(item);
        }
        container.getChildren().setAll(expenses);
    }
}
