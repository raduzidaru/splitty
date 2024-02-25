package commons;

//import java.util.ArrayList;
//import java.util.List;
//
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import static org.junit.jupiter.api.Assertions.*;

class ExpenseTest {
    private Expense expense;
    private Object p1;

    /*
    some tests are now broken, pls fix
     */

//    @BeforeEach
//    void setUp() {
//        this.expense = new Expense("activity", 100.00, p1);
//    }

//    @Test
//    void getTitle() {
//        assertEquals("activity", expense.getTitle());
//    }

//    @Test
//    void setTitle() {
//        expense.setTitle("activityEdit");
//        assertEquals("activityEdit", expense.getTitle());
//    }

//    @Test
//    void getAmount() {
//        assertEquals(100.00, expense.getAmount());
//    }

//    @Test
//    void setAmount() {
//        expense.setAmount(200.00);
//        assertEquals(200.00, expense.getAmount());
//    }

//    @Test
//    void getPayer() {
//        assertEquals(p1, expense.getPayer());
//    }

//    @Test
//    void setPayer() {
//        Object p2 = new Object();
//        expense.setPayer(p2);
//        assertEquals(p2, expense.getPayer());
//    }

//    @Test
//    void getOwingParticipants() {
//        List<Object> owingParticipants = new ArrayList<>();
//        assertEquals(owingParticipants, expense.getOwingParticipants());
//    }

//    @Test
//    void setOwingParticipants() {
//        List<Object> owingParticipants = new ArrayList<>();
//
//        Object p2 = new Object();
//        Object p3 = new Object();
//
//        owingParticipants.add(p2);
//        owingParticipants.add(p3);
//
//        expense.setOwingParticipants(owingParticipants);
//        assertEquals(owingParticipants, expense.getOwingParticipants());
//
//    }

//    @Test
//    void testEquals() {
//        Expense expense2 = new Expense("activity", 100.00, p1);
//        assertEquals(expense, expense2);
//    }

//    @Test
//    void testHashCode() {
//        Expense expense2 = new Expense("activity", 100.00, p1);
//        assertEquals(expense.hashCode(), expense2.hashCode());
//    }


//    @Test
//    void testToString() { //TODO fix this when participant class has been added
//        List<Object> owingParticipants = new ArrayList<>();
//
//        Object p2 = new Object();
//        Object p3 = new Object();
//
//        owingParticipants.add(p2);
//        owingParticipants.add(p3);
//
//        expense.setOwingParticipants(owingParticipants);
//
//        String expectedString = "Expense{" +
//                "title: activity" +
//                ", amount: 100.0" +
//                ", payer: " + p1 +
//                ", owingParticipants: " + owingParticipants +
//                '}';
//        assertEquals(expectedString, expense.toString());
//    }

//    @Test
//    void equalSplit() {
//        List<Object> owingParticipants = new ArrayList<>();
//
//        Object p2 = new Object();
//        Object p3 = new Object();
//
//        owingParticipants.add(p2);
//        owingParticipants.add(p3);
//
//        expense.setOwingParticipants(owingParticipants);
//
//        assertEquals(50.00, expense.equalSplit());
//    }
}