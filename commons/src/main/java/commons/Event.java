package commons;

import java.security.SecureRandom;
import java.util.HashSet;
import java.util.Optional;
import java.util.Random;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.FetchType;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;

@Entity
@Table(name = "event")
public class Event {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String title;
    private String inviteCode;
    @OneToMany(cascade = CascadeType.ALL,
                mappedBy = "event",
                fetch = FetchType.EAGER)
    @JsonIgnore
    private Set<Expense> expenses;
    @ManyToMany(cascade = CascadeType.PERSIST, fetch = FetchType.EAGER)
    private Set<User> users;

    public Event(String title, User creator) {
        this.title = title;
        expenses = new HashSet<>();
        users = new HashSet<>();
        this.generateNewInviteCode(8);
        this.addParticipant(creator);
    }

    // no-arg constructor for database mapping
    @SuppressWarnings("unused")
    public Event(){

    }

    public Event(String title){
        this.title = title;
        expenses = new HashSet<>();
        users = new HashSet<>();
        this.generateNewInviteCode(8);
    }

    /**
     * Generates a length-digit random code each time
     * @return the length-digit code
     */
    public void generateNewInviteCode(int length) {
        char[] chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789"
                .toCharArray();
        StringBuilder result = new StringBuilder();
        Random random = new SecureRandom();
        for (int i = 0; i < length; i++){
            result.append(chars[random.nextInt(chars.length)]);
        }
        this.inviteCode = result.toString();
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Optional<User> addParticipant(User user) {
        return this.users.add(user) ? Optional.of(user) : Optional.empty();
    }

    public boolean removeParticipant(User user) {
        return this.users.remove(user);
    }

    public String getInviteCode() {
        return inviteCode;
    }

    public Set<Expense> getExpenses() {
        return expenses;
    }

    public void addExpense(Expense expense){
        this.expenses.add(expense);
    }

    public Set<User> getUsers() {
        return users;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setInviteCode(String inviteCode) {
        this.inviteCode = inviteCode;
    }

    /**
     * Attempt to join a certain event using an invite-code
     * @param user the participant trying to connect
     * @param entryCode the code they are attempting to enter with
     * @return The participant if the code was valid and the user
     * wasn't already participating
     */
    public Optional<User> join(User user, String entryCode){
        if (!entryCode.equals(inviteCode)) return Optional.empty();
        return addParticipant(user);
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
