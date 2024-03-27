package commons;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.LinkedList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ExpenseTest {
    private Expense expense;
    private Event event;
    private User p1;
    private static final User SOME_USER = new User("User 1", "mail1");
    private static final User ANOTHER_USER = new User("User 2", "mail2");


    @BeforeEach
    void setUp() {
        p1 = SOME_USER;
        this.event = new Event("Trip", SOME_USER);
        this.expense = new Expense("activity", 100.00, p1, event);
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
    void getEvent() {
        assertEquals(event, expense.getEvent());
    }

    @Test
    void setEvent() {
        Event e1 = new Event("New event", new User("New user", "New mail"));
        expense.setEvent(e1);
        assertEquals(expense.getEvent(), e1);
    }

    @Test
    void getOwingParticipants() {
        List<Debt> owingUsers = new LinkedList<>();
        assertEquals(owingUsers, expense.getDebts());
    }

    @Test
    void setDebts() {
        List<Debt> owingUsers = new LinkedList<>();

        User p2 = new User("p2", "mail2");
        User p3 = new User("p3", "mail3");

        Debt d2 = new Debt(p2);
        Debt d3 = new Debt(p3);

        owingUsers.add(d2);
        owingUsers.add(d3);

        expense.setDebts(owingUsers);
        assertEquals(owingUsers, expense.getDebts());

    }

    @Test
    void setOwingUsers() {
        List<User> owingUsers = new LinkedList<>();
        List<Debt> debts = new LinkedList<>();

        User p2 = new User("p2", "mail2");
        User p3 = new User("p3", "mail3");

        owingUsers.add(p2);
        owingUsers.add(p3);

        Debt d2 = new Debt(p2);
        Debt d3 = new Debt(p3);
        debts.add(d2);
        debts.add(d3);

        expense.setOwingUsers(owingUsers);
        assertEquals(debts, expense.getDebts());

    }

    @Test
    void testEquals() {
        Expense expense2 = new Expense("activity", 100.00, p1, expense.getEvent());
        assertEquals(expense, expense2);
    }

    @Test
    void testHashCode() {
        Expense expense2 = new Expense("activity", 100.00, p1, expense.getEvent());
        assertEquals(expense.hashCode(), expense2.hashCode());
    }


    @Test
    void testToString() {
        List<Debt> owingUsers = new LinkedList<>();

        User p2 = new User();
        User p3 = new User();

        Debt d2 = new Debt(p2);
        Debt d3 = new Debt(p3);

        owingUsers.add(d2);
        owingUsers.add(d3);

        expense.setDebts(owingUsers);

        String expectedString = "title: activity" +
                ", amount: 100.0" +
                ", payer: " + p1 +
                ", owingParticipants: " + owingUsers;
        assertEquals(expectedString, expense.toString());
    }

    @Test
    void equalSplit() {
        List<Debt> owingUsers = new LinkedList<>();

        User thirdUser = new User("User 3", "mail3");
        Debt d2 = new Debt(ANOTHER_USER);
        Debt d3 = new Debt(thirdUser);

        owingUsers.add(d2);
        owingUsers.add(d3);

        expense.setDebts(owingUsers);

        assertEquals((double) 100 / 3, expense.equalSplit());
    }
}