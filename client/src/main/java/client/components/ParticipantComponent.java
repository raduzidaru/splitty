package client.components;

import client.scenes.EventOverviewCtrl;
import client.scenes.MainCtrl;

import commons.Debt;
import commons.Expense;
import commons.BankDetails;
import commons.Event;
import commons.User;
import javafx.fxml.FXMLLoader;

import java.io.IOException;
import java.text.DecimalFormat;

public class ParticipantComponent extends BasicComponent
        implements Comparable<ParticipantComponent> {
    private static final DecimalFormat df = new DecimalFormat("0.00");
    private final EventOverviewCtrl eventCtrl;
    private int payCount = 0;
    private BankDetails bankDetails;
    private Event event;
    private final MainCtrl mainCtrl;

    public ParticipantComponent(MainCtrl mainCtrl, EventOverviewCtrl eventCtrl) {
        this.mainCtrl = mainCtrl;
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

    public BankDetails getBankDetails() {
        return bankDetails;
    }

    public void setBankDetails(BankDetails bankDetails) {
        this.bankDetails = bankDetails;
    }

    public Event getEvent() {
        return event;
    }

    public void setEvent(Event event) {
        this.event = event;
    }

    public void onClick() {
        try {
            mainCtrl.showParticipantDetails(getUser(),event);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public User getUser(){
        User u = new User(this.getPrimaryText(), this.getSecondaryText());
        u.setBankDetails(this.bankDetails);
        return u;
    }

    @Override
    public int compareTo(ParticipantComponent o) {
        return Double.compare(getValue(), o.getValue());
    }

    public double setBalance(User user) {
        double totalBalance = 0.0;
        boolean payerFound = false;
        for (Expense expense : eventCtrl.getExpenses()) {
            for (Debt debt : expense.getDebts()) {
                isDebtPaid(debt);
                if (debt.getUser().equals(user)) {
                    if (!user.equals(expense.getPayer()) && !debt.getPaid()) {
                        totalBalance -= expense.equalSplit();
                    } else if (user.equals(expense.getPayer())) {
                        payerFound = true;
                    }
                }
            }

            totalBalance = payerBalance(payerFound, expense, totalBalance);
            payerFound = false;
            resetPayCount();
        }
        return totalBalance;
    }

    public double payerBalance(boolean payerFound, Expense expense, double totalBalance) {
        if (payerFound) {
            double payerPlus =
                    (expense.equalSplit() *
                            (expense.getDebts().size() - 1 - (getPayCount() - 1)));
            totalBalance += payerPlus;
        }
        return totalBalance;
    }

    public void incrementPayCount() {
        payCount = payCount + 1;
    }

    public int getPayCount() {
        return payCount;
    }

    public void resetPayCount() {
        payCount = 0;
    }

    public void isDebtPaid(Debt debt) {
        if (debt.getPaid()) {
            incrementPayCount();
        }
    }

}
