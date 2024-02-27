package commons;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class ParticipantTest {

    @Test
    void constructorTest(){
        User user = new User("Radu");
        Event event = new Event("Test Event", user);
        Participant p1 = new Participant(user, event);
        assertNotNull(p1);
    }

    @Test
    void getUser() {
        User user = new User("Radu");
        Event event = new Event("Test Event", user);
        Participant p1 = new Participant(user, event);
        assertEquals(p1.getUser(), user);
    }


    @Test
    void getUsername() {
        User user = new User("Radu");
        Event event = new Event("Test Event", user);
        Participant p1 = new Participant(user, event);
        assertEquals(p1.getUsername(), "Radu");
    }

    @Test
    void setUsername() {
        User user = new User("Radu");
        Event event = new Event("Test Event", user);
        Participant p1 = new Participant(user, event);
        p1.setUsername("Dan");
        assertEquals(p1.getUsername(), "Dan");
    }

    @Test
    void getEvent() {
        User user = new User("Radu");
        Event event = new Event("Test Event", user);
        Participant p1 = new Participant(user, event);
        assertEquals(p1.getEvent(), event);
    }

    @Test
    void setEvent() {
        User user = new User("Radu");
        Event event = new Event("Test Event", user);
        Participant p1 = new Participant(user, event);
        p1.setEvent(new Event("Test 2", user));
        assertEquals(p1.getEvent(), new Event("Test 2", user));
    }
}
