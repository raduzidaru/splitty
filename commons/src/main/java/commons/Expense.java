package commons;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Expense {
    private String title;
    private double amount;
    private Object payer; //TODO CHANGE OBJECT CLASS TO PARTICIPANT WHEN AVAILABLE!
    private List<Object> owingParticipants; //TODO CHANGE OBJECT CLASS TO PARTICIPANT WHEN AVAILABLE!

    /**
     * Constructor for an expense activity/item
     * @param title     Title of the expense
     * @param amount    Amount of the expense
     * @param payer     The participant that paid for the expense
     */
    public Expense(String title, double amount, Object payer) {
        this.title = title;
        this.amount = amount;
        this.payer = payer;
        this.owingParticipants = new ArrayList<>();
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public Object getPayer() {
        return payer;
    }

    public void setPayer(Object payer) {
        this.payer = payer;
    }

    public List<Object> getOwingParticipants() {
        return owingParticipants;
    }

    public void setOwingParticipants(List<Object> owingParticipants) {
        this.owingParticipants = owingParticipants;
    }

    /**
     * Split the expense amount equally between each participant
     *
     * @return the split amount as a double
     */
    public double equalSplit() {
        int participantsSize = owingParticipants.size();
        return (amount / participantsSize);
    }

    /**
     * Equals method for expense activity/item
     *
     * @param o expense being compared to this expense
     * @return  true if equal, else return false
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Expense expense = (Expense) o;
        return Double.compare(amount, expense.amount) == 0 && Objects.equals(title, expense.title) &&
                Objects.equals(payer, expense.payer) &&
                Objects.equals(owingParticipants, expense.owingParticipants);
    }

    /**
     * Hashcode for expense activity/item
     *
     * @return Hashcode for this expense activity/item
     */
    @Override
    public int hashCode() {
        return Objects.hash(title, amount, payer, owingParticipants);
    }

    @Override
    public String toString() { //TODO change this after Participant class has been added
        return "Expense{" +
                "title: " + title  +
                ", amount: " + amount +
                ", payer: " + payer +
                ", owingParticipants: " + owingParticipants +
                '}';
    }
}
