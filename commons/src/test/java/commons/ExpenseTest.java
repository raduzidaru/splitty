package commons;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ExpenseTest {
    private Expense expense;
    private Object p1;

    @BeforeEach
    void setUp() {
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
    void getPayingParticipant() {
        assertEquals(p1, expense.getPayingParticipant());
    }

    @Test
    void setPayingParticipant() {
        Object p2 = new Object();
        expense.setPayingParticipant(p2);
        assertEquals(p2, expense.getPayingParticipant());
    }

    @Test
    void getReceivingParticipants() {
        List<Object> receivingParticipants = new ArrayList<>();
        assertEquals(receivingParticipants, expense.getReceivingParticipants());
    }

    @Test
    void setReceivingParticipants() {
        List<Object> receivingParticipants = new ArrayList<>();

        Object p2 = new Object();
        Object p3 = new Object();

        receivingParticipants.add(p2);
        receivingParticipants.add(p3);

        expense.setReceivingParticipants(receivingParticipants);
        assertEquals(receivingParticipants, expense.getReceivingParticipants());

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
}