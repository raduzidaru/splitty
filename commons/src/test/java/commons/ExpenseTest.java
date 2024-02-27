package commons;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.HashSet;
import java.util.Set;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ExpenseTest {
    private Expense expense;
    private Participant p1;
    private static final User SOME_USER = new User("User 1");
    private static final User ANOTHER_USER = new User("User 2");


    @BeforeEach
    void setUp() {
        p1 = new Participant(SOME_USER);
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
        Participant p2 = new Participant(ANOTHER_USER);
        expense.setPayer(p2);
        assertEquals(p2, expense.getPayer());
    }

    @Test
    void getOwingParticipants() {
        Set<Participant> owingParticipants = new HashSet<>();
        assertEquals(owingParticipants, expense.getOwingParticipants());
    }

    @Test
    void setOwingParticipants() {
        Set<Participant> owingParticipants = new HashSet<>();

        Participant p2 = new Participant();
        Participant p3 = new Participant();

        owingParticipants.add(p2);
        owingParticipants.add(p3);

        expense.setOwingParticipants(owingParticipants);
        assertEquals(owingParticipants, expense.getOwingParticipants());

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
        Set<Participant> owingParticipants = new HashSet<>();

        Participant p2 = new Participant();
        Participant p3 = new Participant();

        owingParticipants.add(p2);
        owingParticipants.add(p3);

        expense.setOwingParticipants(owingParticipants);

        String expectedString = "Expense{" +
                "title: activity" +
                ", amount: 100.0" +
                ", payer: " + p1 +
                ", owingParticipants: " + owingParticipants +
                '}';
        assertEquals(expectedString, expense.toString());
    }

    @Test
    void equalSplit() {
        Set<Participant> owingParticipants = new HashSet<>();

        User thirdUser = new User("User 3");
        Participant p2 = new Participant(ANOTHER_USER);
        Participant p3 = new Participant(thirdUser);

        owingParticipants.add(p2);
        owingParticipants.add(p3);

        expense.setOwingParticipants(owingParticipants);

        assertEquals(50.00, expense.equalSplit());
    }
}