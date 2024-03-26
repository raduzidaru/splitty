package commons;

import java.util.*;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;


@Entity
@Table(name = "appuser")
@JsonIgnoreProperties({ "owingExpenses", "paidExpenses", "events" })
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @Column(nullable = false, unique = true)
    private String email;
    @Column(nullable = false)
    private String name;

    @Column(nullable = true)
    private BankDetails bankDetails;

    @ManyToMany(cascade = CascadeType.MERGE)
    @JoinTable(name = "expenses_users",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "expense_id"))
    private List<Expense> owingExpenses = new LinkedList<>();

    @OneToMany(cascade = CascadeType.MERGE,
            mappedBy = "payer")
    private List<Expense> paidExpenses = new LinkedList<>();

    @ManyToMany(cascade = CascadeType.MERGE)
    @JoinTable(name = "participants",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "event_id"))
    private List<Event> events = new LinkedList<>();

    @SuppressWarnings("unused")
    public User() {}

    public User(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public Long getId() {
        return id;
    }

    public String getName(){
        return this.name;
    }

    public void setName(String username){
        this.name = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public BankDetails getBankDetails() {
        return bankDetails;
    }

    public void setBankDetails(BankDetails bankDetails) {
        this.bankDetails = bankDetails;
    }

    /**
     * Set all bank details back to null
     */
    public void removeBankDetails() {
        this.bankDetails = null;
    }

    public List<Event> getEvents() {
        return events;
    }

    public List<Expense> getOwingExpenses() {
        return owingExpenses;
    }

    public List<Expense> getPaidExpenses() {
        return paidExpenses;
    }

    @Override
    public String toString() {
        return name;
    }

    @Override
    public boolean equals(Object obj) {
        return EqualsBuilder.reflectionEquals(this, obj);
    }

    @Override
    public int hashCode() {
        return HashCodeBuilder.reflectionHashCode(this);
    }
}
