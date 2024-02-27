package commons;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.HashSet;
import java.util.Optional;

import org.junit.jupiter.api.Test;

class EventTest {

    private static final User SOME_USER = new User("User 1");
    private static final User ANOTHER_USER = new User("User 2");


    @Test
    void constructorTest(){
        Event event = new Event("Trip", SOME_USER);
        Optional<Participant> participant = event.addParticipant(ANOTHER_USER);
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
        Optional<Participant> participant = event.addParticipant(ANOTHER_USER);

        HashSet<Object> participants = new HashSet<>();
        participants.add(new Participant(SOME_USER));
        participants.add(participant.get());
        assertEquals(participants, event.getParticipants());
    }

    @Test
    void getParticipant() {
        Event event = new Event("Trip",SOME_USER);
        Participant participant1 = new Participant(SOME_USER);
        Participant participant2 = event.addParticipant(ANOTHER_USER).get();
        assertEquals(participant1, event.getParticipant(SOME_USER).get());
        assertEquals(participant2, event.getParticipant(ANOTHER_USER).get());
    }

    @Test
    void removeParticipant() {
        Event event = new Event("Trip",SOME_USER);
        event.addParticipant(ANOTHER_USER);

        assertTrue(event.removeParticipant(ANOTHER_USER));

        HashSet<Object> participants = new HashSet<>();
        participants.add(new Participant(SOME_USER));

        assertEquals(participants, event.getParticipants());
        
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
        Expense expense = new Expense("Fuel", 95.50d, new Participant(SOME_USER));
        event.addExpense(expense);

        HashSet<Expense> expenses = new HashSet<>();
        expenses.add(expense);

        assertEquals(expenses, event.getExpenses());
    }

    @Test
    void getExpense() {
        Event event = new Event("Trip", SOME_USER);
        HashSet<Object> expenses = new HashSet<>();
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

        HashSet<Object> participants = new HashSet<>();
        participants.add(new Participant(SOME_USER));

        String correctCode = event.getInviteCode();
        String wrongCode = "ABCDEFG";

        assertTrue(event.join(ANOTHER_USER, wrongCode).isEmpty());
        assertEquals(participants, event.getParticipants());

        Optional<Participant> participant = event.join(ANOTHER_USER, correctCode);
        assertTrue(participant.isPresent());

        participants.add(participant.get());
        assertEquals(participants, event.getParticipants());
    }
}