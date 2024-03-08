package commons;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;


@Entity
@Table(name = "appuser")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;
    @Column(nullable = false, unique = true)
    private String email;
    @Column(nullable = false)
    private String name;

    @Column(nullable = true)
    private BankDetails bankDetails;

    @ManyToMany(cascade = CascadeType.PERSIST)
    private Set<Expense> expenses;
    @ManyToMany(cascade = CascadeType.PERSIST)
    private Set<Event> events;

    @SuppressWarnings("unused")
    public User() {}

    public User(String name, String email) {
        this.name = name;
        this.email = email;
        this.events = new HashSet<>();
        this.expenses = new HashSet<>();
    }

    public long getId() {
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

    @Override
    public String toString() {
        String result = "";
        result += "User named " + this.name;
        if (this.email != null){
            result += " with email: " + this.email;
        }
        return result;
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
