package commons;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class DebtTest {
    private static final User u1 = new User("User 1", "mail1");
    private static final User u2 = new User("User 2", "mail2");

    @Test
    void constructorTest() {
        Debt debt = new Debt(u1);
        assertNotNull(debt);
    }

    @Test
    void getUserTest() {
        Debt debt = new Debt(u1);
        assertEquals(debt.getUser(), u1);
    }

    @Test
    void getPaid() {
        Debt debt = new Debt(u1);
        assertFalse(debt.getPaid());
    }

    @Test
    void setPaid() {
        Debt debt = new Debt(u1);
        debt.setPaid(true);
        assertTrue(debt.getPaid());
        debt.setPaid(false);
        assertFalse(debt.getPaid());
    }

    @Test
    void testEquals() {
        Debt d1 = new Debt(u1);
        Debt d2 = new Debt(u1);
        Debt d3 = new Debt(u2);
        assertEquals(d1, d2);
        assertNotEquals(d1, d3);
    }

    @Test
    void testHashCode() {
        Debt d1 = new Debt(u1);
        Debt d2 = new Debt(u1);
        Debt d3 = new Debt(u2);
        assertEquals(d1.hashCode(), d2.hashCode());
        assertNotEquals(d1.hashCode(), d3.hashCode());
    }

    @Test
    void testToString() {
        Debt d1 = new Debt(u1);
        assertEquals(d1.toString(), "user: " + u1.toString() + ", paid: false");
    }
}
