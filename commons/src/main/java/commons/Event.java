package commons;

import java.security.SecureRandom;
import java.util.*;

import jakarta.persistence.*;

import org.apache.commons.lang3.builder.HashCodeBuilder;

@Entity
@Table(name = "event")
//@JsonIgnoreProperties({ "expenses" })
public class Event{
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String title;
    private String inviteCode;
    private Date lastUpdated;
    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
//    @JoinTable(name = "participants",
//            joinColumns = @JoinColumn(name = "event_id"),
//            inverseJoinColumns = @JoinColumn(name = "user_id"))
    private List<User> users = new LinkedList<>();
    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<Expense> expenses = new LinkedList<>();

    public Event(String title) {
        this.title = title;
        this.generateNewInviteCode(8);
        this.lastUpdated = new Date();
    }

    // no-arg constructor for database mapping
    @SuppressWarnings("unused")
    public Event(){
        this.lastUpdated = new Date();
    }

    public static String generateRandomCode(int length) {
        char[] chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789"
                .toCharArray();
        StringBuilder result = new StringBuilder();
        Random random = new SecureRandom();
        for (int i = 0; i < length; i++){
            result.append(chars[random.nextInt(chars.length)]);
        }
        return result.toString();
    }

    /**
     * Generates a length-digit random code each time
     * @return the length-digit code
     */
    public void generateNewInviteCode(int length) {
        this.inviteCode = generateRandomCode(length);
    }

    public String getTitle() {
        return title;
    }
    public Date getLastUpdated(){
        return lastUpdated;
    }
    public void setLastUpdated(Date date){
        this.lastUpdated = date;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Optional<Expense> addExpense(Expense e) {
        if (this.expenses.contains(e)) {
            return Optional.empty();
        }
        this.expenses.add(e);
        return Optional.of(e);
    }

    public boolean removeExpense(Expense e) {
        return this.expenses.remove(e);
    }

    public void resetExpenses(){
        expenses = new LinkedList<>();
    }

    public void setExpenses(List<Expense> expenses){
        this.expenses = expenses;
    }

    public List<Expense> getExpenses(){
        return expenses;
    }

    public Optional<User> addParticipant(User user) {
        if (this.users.contains(user)) {
            return Optional.empty();
        }
        this.users.add(user);
        return Optional.of(user);
    }

    public boolean removeParticipant(User user) {
        return this.users.remove(user);
    }

    public String getInviteCode() {
        return inviteCode;
    }

    public List<User> getUsers() {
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

    public Optional<User> findParticipantByName(String name){
        for (User u: users){
            if (u.getName().equals(name))
                return Optional.of(u);
        }

        return Optional.empty();
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null || obj.getClass() != this.getClass()){
            return false;
        }

        return Objects.equals(this.getId(), ((Event) obj).getId());
    }

    @Override
    public int hashCode() {
        return HashCodeBuilder.reflectionHashCode(this);
    }
}
