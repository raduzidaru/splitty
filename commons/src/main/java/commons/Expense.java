package commons;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;


@Entity
@Table(name = "expense")
public class Expense {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String title;
    private double amount;
    @ManyToOne(cascade = CascadeType.MERGE)
    private User payer;
    @ManyToMany(cascade = CascadeType.MERGE)
    private Set<User> owingUsers;
    @ManyToOne
    @JoinColumn(name = "event_id")
    private Event event;

    /**
     * Constructor for an expense activity/item
     * @param title     Title of the expense
     * @param amount    Amount of the expense
     * @param payer     The participant that paid for the expense
     */
    public Expense(String title, double amount, User payer) {
        this.title = title;
        this.amount = amount;
        this.payer = payer;
        this.owingUsers = new HashSet<>();
    }

    // no-arg constructor for entity mapping
    @SuppressWarnings("unused")
    public Expense() {

    }

    public Event getEvent() {
        return event;
    }

    public void setEvent(Event event) {
        this.event = event;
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

    public User getPayer() {
        return payer;
    }

    public void setPayer(User payer) {
        this.payer = payer;
    }

    public Set<User> getOwingParticipants() {
        return owingUsers;
    }

    public void setOwingParticipants(Set<User> owingUsers) {
        this.owingUsers = owingUsers;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Split the expense amount equally between each participant
     *
     * @return the split amount as a double
     */
    public double equalSplit() {
        int participantsSize = owingUsers.size();
        return (amount / (participantsSize + 1));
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
        return  "title: " + title  +
                ", amount: " + amount +
                ", payer: " + payer +
                ", owingParticipants: " + owingUsers;
    }
}
