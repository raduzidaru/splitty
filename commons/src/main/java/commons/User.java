package commons;

import jakarta.persistence.*;
import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;

import java.util.List;

import static org.apache.commons.lang3.builder.ToStringStyle.MULTI_LINE_STYLE;

@Entity
@Table(name = "appuser")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    public long id;

    @Column(unique = true)
    private String email;

    // This should be integrated with the event class
    @OneToMany(cascade = CascadeType.PERSIST)
    private List<Event> events;

    // This should be integrated with the participant class
    @OneToMany(cascade = CascadeType.PERSIST)
    private List<Participant> participants;

    public User(String email, List<Event> events, List<Participant> participants) {
        this.email = email;
        this.events = events;
        this.participants = participants;
    }

    public User(String email) {
        this.email = email;
    }

    public User() {
        // for object mappers
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<Event> getEvents() {
        return events;
    }

    public void setEvents(List<Event> events) {
        this.events = events;
    }

    public List<Participant> getParticipants() {
        return participants;
    }

    public void setParticipants(List<Participant> participants) {
        this.participants = participants;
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
        String result = "";
        if (events != null) {
            result = "events: " + events.toString() + "\n";
        }

        if (participants != null) {
            result += "participants: " + participants.toString() + "\n";
        }

        return new ToStringBuilder(this, MULTI_LINE_STYLE)
                .append("email", email)
                .append(result)
                .toString();
    }
}
