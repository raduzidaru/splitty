package commons;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "Expense")
public class Expense {
    @Id
    @SequenceGenerator(
            name = "event_generator",
            sequenceName = "ENTITY_SEQ",
            allocationSize = 1
    )
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "event_generator"
    )
    private long id;

    @ManyToOne
    @JoinColumn(name = "event_id", nullable = false)
    private Event event;

    private String title;
    private double amount;
    @ManyToOne
    private Participant payer; //TODO CHANGE OBJECT CLASS TO PARTICIPANT WHEN AVAILABLE!
    @ManyToMany
    private Set<Participant> owingParticipants; //TODO CHANGE OBJECT CLASS TO PARTICIPANT WHEN AVAILABLE!

    /**
     * Constructor for an expense activity/item
     * @param title     Title of the expense
     * @param amount    Amount of the expense
     * @param payer     The participant that paid for the expense
     */
    public Expense(String title, double amount, Participant payer) {
        this.title = title;
        this.amount = amount;
        this.payer = payer;
        this.owingParticipants = new HashSet<>();
    }

    // no-arg constructor for entity mapping
    public Expense() {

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

    public void setPayer(Participant payer) {
        this.payer = payer;
    }

    public Set<Participant> getOwingParticipants() {
        return owingParticipants;
    }

    public void setOwingParticipants(Set<Participant> owingParticipants) {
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
        return Double.compare(amount, expense.amount) == 0 && title.equals(expense.title) &&
                payer.equals(expense.payer) &&
                owingParticipants.equals(expense.owingParticipants);
    }

    /**
     * Hashcode for expense activity/item
     *
     * @return Hashcode for this expense activity/item
     */
    @Override
    public int hashCode() {
        return title.hashCode() +
                (int)(amount * 23.0) +
                payer.hashCode() +
                owingParticipants.hashCode();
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
