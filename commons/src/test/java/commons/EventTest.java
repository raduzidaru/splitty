package commons;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.LinkedList;
import java.util.Optional;

import org.junit.jupiter.api.Test;

class EventTest {

    private static final User SOME_USER = new User("User 1", "mail1");
    private static final User ANOTHER_USER = new User("User 2", "mail2");


    @Test
    void constructorTest(){
        Event event = new Event("Trip", SOME_USER);
        Optional<User> participant = event.addParticipant(ANOTHER_USER);
        event.addExpense(new Expense("Fuel", 99.30d, participant.get()));
        assertNotNull(event);
    }

    @Test
    void getTitle() {
        Event event = new Event("Trip",SOME_USER);
        assertEquals("Trip",event.getTitle());
    }

    @Test
    void setTitle() {
        Event event = new Event("Trip",SOME_USER);
        event.setTitle("Cinema");
        assertEquals("Cinema",event.getTitle());
    }

    @Test
    void addParticipants() {
        Event event = new Event("Trip",SOME_USER);
        event.addParticipant(ANOTHER_USER);
        LinkedList<User> participants = new LinkedList<>();
        participants.add(SOME_USER);
        participants.add(ANOTHER_USER);
        assertEquals(participants, event.getUsers());
    }

    @Test
    void removeParticipant() {
        Event event = new Event("Trip",SOME_USER);
        event.addParticipant(ANOTHER_USER);

        assertTrue(event.removeParticipant(ANOTHER_USER));

        LinkedList<Object> participants = new LinkedList<>();
        participants.add(SOME_USER);

        assertEquals(participants, event.getUsers());
        
        assertFalse(event.removeParticipant(ANOTHER_USER));
    }

    @Test
    void getInviteCode() {
        Event event = new Event("Trip",SOME_USER);
        System.out.println(event.getInviteCode());
    }

    @Test
    void addExpenses() {
        Event event = new Event("Trip", SOME_USER);
        Expense expense = new Expense("Fuel", 95.50d, SOME_USER);
        event.addExpense(expense);

        LinkedList<Expense> expenses = new LinkedList<>();
        expenses.add(expense);

        assertEquals(expenses, event.getExpenses());
    }

    @Test
    void getExpense() {
        Event event = new Event("Trip", SOME_USER);
        LinkedList<Object> expenses = new LinkedList<>();
        assertEquals(expenses, event.getExpenses());
    }

//    @Test
//    void getAdmin() {
//        Event event = new Event("Trip","John Smith");
//        assertEquals("John Smith",event.getAdmin());
//    }

    @Test
    void joinEvent() {
        Event event = new Event("Trip",SOME_USER);

        LinkedList<Object> participants = new LinkedList<>();
        participants.add(SOME_USER);

        String correctCode = event.getInviteCode();
        String wrongCode = "ABCDEFG";

        assertTrue(event.join(ANOTHER_USER, wrongCode).isEmpty());
        assertEquals(participants, event.getUsers());

        Optional<User> participant = event.join(ANOTHER_USER, correctCode);
        assertTrue(participant.isPresent());

        participants.add(participant.get());
        assertEquals(participants, event.getUsers());
    }
}