package commons;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.HashSet;
import java.util.Set;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ExpenseTest {
    private Expense expense;
    private User p1;
    private static final User SOME_USER = new User("User 1", "mail1");
    private static final User ANOTHER_USER = new User("User 2", "mail2");


    @BeforeEach
    void setUp() {
        p1 = SOME_USER;
        Event event = new Event("Trip", SOME_USER);
        this.expense = new Expense("activity", 100.00, p1);
    }

    @Test
    void getTitle() {
        assertEquals("activity", expense.getTitle());
    }

    @Test
    void setTitle() {
        expense.setTitle("activityEdit");
        assertEquals("activityEdit", expense.getTitle());
    }

    @Test
    void getAmount() {
        assertEquals(100.00, expense.getAmount());
    }

    @Test
    void setAmount() {
        expense.setAmount(200.00);
        assertEquals(200.00, expense.getAmount());
    }

    @Test
    void getPayer() {
        assertEquals(p1, expense.getPayer());
    }

    @Test
    void setPayer() {
        User p2 = ANOTHER_USER;
        expense.setPayer(p2);
        assertEquals(p2, expense.getPayer());
    }

    @Test
    void getOwingParticipants() {
        Set<User> owingUsers = new HashSet<>();
        assertEquals(owingUsers, expense.getOwingParticipants());
    }

    @Test
    void setOwingParticipants() {
        Set<User> owingUsers = new HashSet<>();

        User p2 = new User();
        User p3 = new User();

        owingUsers.add(p2);
        owingUsers.add(p3);

        expense.setOwingParticipants(owingUsers);
        assertEquals(owingUsers, expense.getOwingParticipants());

    }

    @Test
    void testEquals() {
        Expense expense2 = new Expense("activity", 100.00, p1);
        assertEquals(expense, expense2);
    }

    @Test
    void testHashCode() {
        Expense expense2 = new Expense("activity", 100.00, p1);
        assertEquals(expense.hashCode(), expense2.hashCode());
    }


    @Test
    void testToString() { //TODO fix this when participant class has been added
        Set<User> owingUsers = new HashSet<>();

        User p2 = new User();
        User p3 = new User();

        owingUsers.add(p2);
        owingUsers.add(p3);

        expense.setOwingParticipants(owingUsers);

        String expectedString = "Expense{" +
                "title: activity" +
                ", amount: 100.0" +
                ", payer: " + p1 +
                ", owingParticipants: " + owingUsers +
                '}';
        assertEquals(expectedString, expense.toString());
    }

    @Test
    void equalSplit() {
        Set<User> owingUsers = new HashSet<>();

        User thirdUser = new User("User 3", "mail3");
        User p2 = ANOTHER_USER;
        User p3 = thirdUser;

        owingUsers.add(p2);
        owingUsers.add(p3);

        expense.setOwingParticipants(owingUsers);

        assertEquals(50.00, expense.equalSplit());
    }
}