package commons;

import java.security.SecureRandom;
import java.util.HashSet;
import java.util.Optional;
import java.util.Random;
import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;

@Entity
@Table(name = "event")
public class Event {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;

    private String title;
    private String inviteCode;
    @OneToMany(cascade = CascadeType.ALL)
    private Set<Expense> expenses;
    @OneToMany(cascade = CascadeType.ALL)
    private Set<Participant> participants;

    public Event(String title, User creator) {
        this.title = title;
        expenses = new HashSet<>();
        inviteCode = randomCodeGenerator(8);

        participants = new HashSet<>();
        this.addParticipant(creator);
    }

    // no-arg constructor for database mapping
    @SuppressWarnings("unused")
    public Event(){

    }

    /**
     * Generates a length-digit random code each time
     * @return the length-digit code
     */
    private String randomCodeGenerator(int length) {
        char[] chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789"
                .toCharArray();
        StringBuilder result = new StringBuilder();
        Random random = new SecureRandom();
        for (int i = 0; i < length; i++){
            result.append(chars[random.nextInt(chars.length)]);
        }
        return result.toString();
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Set<Participant> getParticipants() {
        return participants;
    }

    public Optional<Participant> getParticipant(User user) {
        for (Participant participant : participants) {
            if (participant.getUser().equals(user)) {
                return Optional.of(participant);
            }
        }
        return Optional.empty();
    }

    public Optional<Participant> addParticipant(User user) {
        Participant participant = new Participant(user);
        if (this.participants.contains(participant)) return Optional.empty();
        this.participants.add(participant);
        return Optional.of(participant);
    }

    public boolean removeParticipant(User user) {
        for (Participant participant : participants) {
            if (participant.getUser().equals(user)) {
                return this.participants.remove(participant);
            }
        }
        return false;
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

    /**
     * Attempt to join a certain event using an invite code
     * @param user the participant trying to connect
     * @param entryCode the code they are attempting to enter with
     * @return The participant if the code was valid and the user
     * wasn't already participating
     */
    public Optional<Participant> join(User user, String entryCode){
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
