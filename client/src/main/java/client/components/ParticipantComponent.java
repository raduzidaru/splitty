package client.components;

import client.scenes.EventOverviewCtrl;
import commons.Debt;
import commons.Expense;
import commons.User;
import javafx.fxml.FXMLLoader;

import java.io.IOException;
import java.text.DecimalFormat;

public class ParticipantComponent extends BasicComponent
        implements Comparable<ParticipantComponent> {
    private static final DecimalFormat df = new DecimalFormat("0.00");
    private final EventOverviewCtrl eventCtrl;

    public ParticipantComponent(EventOverviewCtrl eventCtrl) {
        this.eventCtrl = eventCtrl;

        FXMLLoader fxmlLoader = new FXMLLoader(
                getClass().getResource("/client/components/ParticipantComponent.fxml"));
        fxmlLoader.setRoot(this);
        fxmlLoader.setController(this);

        try {
            fxmlLoader.load();
        } catch (IOException exception) {
            throw new RuntimeException(exception);
        }

        initialize();
    }

    public void onClick() {
        System.out.println("Clicked on " + getPrimaryText());
    }

    @Override
    public int compareTo(ParticipantComponent o) {
        return Double.compare(getValue(), o.getValue());
    }

    public double setBalance(User user) {
        double totalBalance = 0.0;
        for (Expense expense : eventCtrl.getExpenses()) {
            for (Debt debt : expense.getDebts()) {
                if (debt.getUser().equals(user) && user.equals(expense.getPayer())) {
                    double payerPlus = (expense.equalSplit() * (expense.getDebts().size() - 1));
                    totalBalance += payerPlus;
                } else if (debt.getUser().equals(user)
                        && !user.equals(expense.getPayer())
                        && !debt.getPaid()) {
                    totalBalance -= expense.equalSplit();
                }
            }
        }
        return totalBalance;
    }
}
