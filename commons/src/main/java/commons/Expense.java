package commons;

import java.util.Date;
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
    private Date lastUpdated;
    @ManyToOne(cascade = CascadeType.MERGE)
    private User payer;
    @OneToMany(cascade = CascadeType.ALL,
            fetch = FetchType.EAGER)
    private List<Debt> debts = new LinkedList<>();
    @ManyToOne(cascade = CascadeType.MERGE)
    @JoinColumn(name = "event_id", nullable = false, foreignKey =
        // Fuck you JPA
        @ForeignKey(value = ConstraintMode.CONSTRAINT, foreignKeyDefinition =
                "FOREIGN KEY (event_id) REFERENCES EVENT(id) ON DELETE CASCADE"))
    private Event event;

    /**
     * Constructor for an expense activity/item
     * @param title     Title of the expense
     * @param amount    Amount of the expense
     * @param payer     The participant that paid for the expense
     */
    public Expense(String title, double amount, User payer, Event event) {
        this.title = title;
        this.amount = amount;
        this.payer = payer;
        this.event = event;
        this.lastUpdated = new Date();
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
    public Date getLastUpdated(){
        return lastUpdated;
    }
    public void setLastUpdated(Date date){
        this.lastUpdated = date;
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

    public List<Debt> getDebts() {
        return debts;
    }

    public void setDebts(List<Debt> debts) {
        this.debts = debts;
    }

    public void setOwingUsers(List<User> users) {
        List<Debt> debts = new LinkedList<>();
        for (User user : users) {
            debts.add(new Debt(user));
        }
        this.debts = debts;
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
        int participantsSize = debts.size();
        return (amount / participantsSize);
    }

    @Override
    public boolean equals(Object obj) {
        return EqualsBuilder.reflectionEquals(this, obj, "lastUpdated");
    }

    @Override
    public int hashCode() {
        return HashCodeBuilder.reflectionHashCode(this, "lastUpdated");
    }

    @Override
    public String toString() {
        return  "title: " + title  +
                ", amount: " + amount +
                ", payer: " + payer +
                ", owingParticipants: " + debts;
    }
}
