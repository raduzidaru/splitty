package commons;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class UserTest {
    private static final User SOME_USER = new User();
    private static final Event SOME_EVENT = new Event("the best party of the year", SOME_USER);

    @Test
    public void checkConstructor() {
        User u = new User("Name");
        assertEquals("Name", u.getName());
        assertNull(u.getEvents());
        assertNull(u.getParticipants());
    }

    @Test
    public void checkEmptyConstructor() {
        User u = new User();
        assertNull(u.getName());
        assertNull(u.getEvents());
        assertNull(u.getParticipants());
    }

    @Test
    public void equalsHashCode() {
        User a = new User("a");
        User b = new User("a");
        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
    }

    @Test
    public void notEqualsHashCode() {
        User a = new User("a");
        User b = new User("b");
        assertNotEquals(a, b);
        assertNotEquals(a.hashCode(), b.hashCode());
    }

    @Test
    public void hasToString() {
        String actual = new User("Name").toString();
        System.out.println(actual);
        assertTrue(actual.contains("Name"));

        // Add once the toString method is implemented in teh event/particpant classees
        //  assertTrue(actual.contains("the best party of the year"));
    }

}
