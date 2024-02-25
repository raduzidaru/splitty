package commons;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class UserTest {
    private static final Participant SOME_PARTICIPANT = new Participant();
    private static final Event SOME_EVENT = new Event("the best party of the year", SOME_PARTICIPANT);

    @Test
    public void checkConstructor() {
        User u = new User("a", List.of(SOME_EVENT), List.of(SOME_PARTICIPANT));
        assertEquals("a", u.getEmail());
        assertEquals(List.of(SOME_EVENT), u.getEvents());
        assertEquals(List.of(SOME_PARTICIPANT), u.getParticipants());
    }

    @Test
    public void checkEmptyConstructor() {
        User u = new User();
        assertNull(u.getEmail());
        assertNull(u.getEvents());
        assertNull(u.getParticipants());
    }

    @Test
    public void checkNoEventsAndParticipantsConstructor() {
        User u = new User("a");
        assertEquals("a", u.getEmail());
        assertNull(u.getEvents());
        assertNull(u.getParticipants());
    }

    @Test
    public void equalsHashCode() {
        User a = new User("a", List.of(SOME_EVENT), List.of(SOME_PARTICIPANT));
        User b = new User("a", List.of(SOME_EVENT), List.of(SOME_PARTICIPANT));
        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
    }

    @Test
    public void notEqualsHashCode() {
        User a = new User("a", List.of(SOME_EVENT), List.of(SOME_PARTICIPANT));
        User b = new User("b", List.of(SOME_EVENT), List.of(SOME_PARTICIPANT));
        assertNotEquals(a, b);
        assertNotEquals(a.hashCode(), b.hashCode());
    }

    @Test
    public void hasToString() {
        String actual = new User("test@gmail.com", List.of(SOME_EVENT), List.of(SOME_PARTICIPANT)).toString();
        System.out.println(actual);
        assertTrue(actual.contains("test@gmail.com"));

        // Add once the toString method is implemented in teh event/particpant classees
        //  assertTrue(actual.contains("the best party of the year"));
    }

}
