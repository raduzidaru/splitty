package commons;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;


@Entity
@Table(name = "expense")
public class Expense {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;

    private String title;
    private double amount;
    @ManyToOne(cascade = CascadeType.ALL)
    private Participant payer;
    @ManyToMany(cascade = CascadeType.ALL)
    private Set<Participant> owingParticipants;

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
    @SuppressWarnings("unused")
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

    @Override
    public boolean equals(Object obj) {
        return EqualsBuilder.reflectionEquals(this, obj);
    }

    @Override
    public int hashCode() {
        return HashCodeBuilder.reflectionHashCode(this);
    }

    @Override
    public String toString() {
        return "Expense{" +
                "title: " + title  +
                ", amount: " + amount +
                ", payer: " + payer +
                ", owingParticipants: " + owingParticipants +
                '}';
    }
}
