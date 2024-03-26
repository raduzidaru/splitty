package commons;

import java.util.LinkedList;
import java.util.List;

import jakarta.persistence.*;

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
    @JoinTable(name = "expenses_users",
            joinColumns = @JoinColumn(name = "expense_id"),
            inverseJoinColumns = @JoinColumn(name = "user_id"))
    private List<User> owingUsers = new LinkedList<>();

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

    public List<User> getOwingParticipants() {
        return owingUsers;
    }

    public void setOwingParticipants(List<User> owingUsers) {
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
