package commons;

import jakarta.persistence.*;

@Entity
@Table(name = "Participant")
public class Participant {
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

    @ManyToOne
    @JoinColumn(name = "event_id", nullable = false)
    private Event event;
    public Participant(){

    }
}
