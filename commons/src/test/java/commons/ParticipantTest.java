package commons;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;

public class ParticipantTest {

    @Test
    void constructorTest(){
        User user = new User("Radu");
        Event event = new Event("Test Event", user);
        Participant p1 = new Participant(user);
        assertNotNull(p1);
    }

    @Test
    void getUser() {
        User user = new User("Radu");
        Event event = new Event("Test Event", user);
        Participant p1 = new Participant(user);
        assertEquals(p1.getUser(), user);
    }


    @Test
    void getUsername() {
        User user = new User("Radu");
        Event event = new Event("Test Event", user);
        Participant p1 = new Participant(user);
        assertEquals(p1.getUsername(), "Radu");
    }

    @Test
    void setUsername() {
        User user = new User("Radu");
        Event event = new Event("Test Event", user);
        Participant p1 = new Participant(user);
        p1.setUsername("Dan");
        assertEquals(p1.getUsername(), "Dan");
    }
}
