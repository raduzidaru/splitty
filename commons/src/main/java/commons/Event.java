package commons;

import java.security.SecureRandom;
import java.util.*;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

import org.apache.commons.lang3.builder.HashCodeBuilder;

@Entity
@Table(name = "event")
@JsonIgnoreProperties({ "expenses" })
public class Event{
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String title;
    private String inviteCode;
    private Date lastUpdated;
    @ManyToMany(cascade = CascadeType.PERSIST, fetch = FetchType.EAGER)
    @JoinTable(name = "participants",
            joinColumns = @JoinColumn(name = "event_id"),
            inverseJoinColumns = @JoinColumn(name = "user_id"))
    private List<User> users = new LinkedList<>();

    public Event(String title, User creator) {
        this.title = title;
        this.generateNewInviteCode(8);
        this.addParticipant(creator);
        this.lastUpdated = new Date();
    }

    // no-arg constructor for database mapping
    @SuppressWarnings("unused")
    public Event(){
        this.lastUpdated = new Date();
    }

    public Event(String title){
        this.title = title;
        this.lastUpdated = new Date();
        this.generateNewInviteCode(8);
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
