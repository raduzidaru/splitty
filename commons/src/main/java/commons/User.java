package commons;

import jakarta.persistence.*;
import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;

import java.util.ArrayList;
import java.util.List;

import static org.apache.commons.lang3.builder.ToStringStyle.MULTI_LINE_STYLE;

@Entity
@Table(name = "appuser")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    public long id;

    private String name;

    // This should be integrated with the event class
    @OneToMany(cascade = CascadeType.PERSIST)
    private List<Event> events;

    // This should be integrated with the participant class
    @OneToMany(cascade = CascadeType.PERSIST)
    private List<Participant> participants;

    public User(String name) {
        this.name = name;
        this.events = new ArrayList<>();
        this.participants = new ArrayList<>();
    }

    @SuppressWarnings("unused")
    public User() {
        // for object mappers
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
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
                .append("name", name)
                .append(result)
                .toString();
    }
}
