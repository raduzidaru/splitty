package commons;

import jakarta.persistence.*;

import java.security.SecureRandom;
import java.util.*;

@Entity
@Table(name="Event")
public class Event {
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

    private String title;
    private String inviteCode;
    @OneToMany(mappedBy = "event")
    private Set<Expense> expenses;
    @OneToMany(mappedBy = "event")
    private Set<Participant> participants;

    public Event(String title, Participant creator) {
        this.title = title;
        participants = new HashSet<>();
        participants.add(creator);
        expenses = new HashSet<>();
        inviteCode = randomCodeGenerator(8);
    }

    // no-arg constructor for database mapping
    public Event(){

    }

    /**
     * Generates a length-digit random code each time
     * @return the length-digit code
     */
    private String randomCodeGenerator(int length) {
        char[] chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789".toCharArray();
        StringBuilder result = new StringBuilder();
        Random random = new SecureRandom();
        for(int i = 0; i < length; i++){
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

    public void addParticipant(Participant participant) {
        if(!participants.contains(participant)){
            this.participants.add(participant);
        }
    }

    public void removeParticipant(Participant participant) {
        if(participants.contains(participant)){
            this.participants.remove(participant);
        }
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
     * @param participant the participant trying to connect
     * @param entryCode the code they are attempting to enter with
     * @return true if joined successfully, false otherwise
     */
    public boolean join(Participant participant, String entryCode){
        if(!entryCode.equals(inviteCode)) return false;
        participants.add(participant);
        return true;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Event event = (Event) o;
        return Objects.equals(title, event.title) && Objects.equals(inviteCode, event.inviteCode) && Objects.equals(expenses, event.expenses) && Objects.equals(participants, event.participants);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, inviteCode, expenses, participants);
    }
}
