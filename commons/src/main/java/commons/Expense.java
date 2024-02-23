package commons;

import java.util.List;
import java.util.Objects;

public class Expense {
    private String title;
    private double amount;
    private Object payingParticipant; //TODO CHANGE OBJECT CLASS TO PARTICIPANT WHEN AVAILABLE!
    private List<Object> receivingParticipants; //TODO CHANGE OBJECT CLASS TO PARTICIPANT WHEN AVAILABLE!

    public Expense(String title, double amount, Object payingParticipant, List<Object> receivingParticipants) {
        this.title = title;
        this.amount = amount;
        this.payingParticipant = payingParticipant;
        this.receivingParticipants = receivingParticipants;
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

    public Object getPayingParticipant() {
        return payingParticipant;
    }

    public void setPayingParticipant(Object payingParticipant) {
        this.payingParticipant = payingParticipant;
    }

    public List<Object> getReceivingParticipants() {
        return receivingParticipants;
    }

    public void setReceivingParticipants(List<Object> receivingParticipants) {
        this.receivingParticipants = receivingParticipants;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Expense expense = (Expense) o;
        return Double.compare(amount, expense.amount) == 0 && Objects.equals(title, expense.title) && Objects.equals(payingParticipant, expense.payingParticipant) && Objects.equals(receivingParticipants, expense.receivingParticipants);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, amount, payingParticipant, receivingParticipants);
    }
}
