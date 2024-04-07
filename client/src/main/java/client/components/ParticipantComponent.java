package client.components;

import client.scenes.EventOverviewCtrl;
import client.scenes.MainCtrl;

import commons.Debt;
import commons.Expense;
import commons.BankDetails;
import commons.Event;
import commons.User;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Label;

import java.io.IOException;
import java.text.DecimalFormat;

public class ParticipantComponent extends BasicComponent
        implements Comparable<ParticipantComponent> {
    private MainCtrl mainCtrl;
    private EventOverviewCtrl eventCtrl;
    private User user;
    private int payCount = 0;

    @FXML
    private Label emailLabel;

    public ParticipantComponent() {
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

    public Event getEvent() {
        return eventCtrl.getEvent();
    }

    public User getUser(){
        return user;
    }

    public void setUser(MainCtrl mainCtrl, EventOverviewCtrl eventCtrl, User user) {
        this.mainCtrl = mainCtrl;
        this.eventCtrl = eventCtrl;
        this.user = user;
        setPrimaryText(user.getName());
        emailLabel.setText(user.getEmail());
        setBalance();
    }

    public void onClick() {
        try {
            mainCtrl.showParticipantDetails(user, getEvent());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public int compareTo(ParticipantComponent o) {
        return Double.compare(getValue(), o.getValue());
    }

    public double setBalance() {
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
