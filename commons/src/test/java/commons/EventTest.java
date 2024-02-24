package commons;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class EventTest {

    @Test
    void constructorTest(){
        Event event = new Event("Trip","John Smith");
        event.addParticipant("Mary");
        event.addExpense("Bowling");
        assertNotNull(event);
    }

    @Test
    void getTitle() {
        Event event = new Event("Trip","John Smith");
        assertEquals("Trip",event.getTitle());
    }

    @Test
    void setTitle() {
        Event event = new Event("Trip","John Smith");
        event.setTitle("Cinema");
        assertEquals("Cinema",event.getTitle());
    }

    @Test
    void getParticipants() {
    }

    @Test
    void addParticipant() {
    }

    @Test
    void removeParticipant() {
    }

    @Test
    void getInviteCode() {
    }

    @Test
    void getExpenses() {
    }

    @Test
    void addExpense() {
    }

    @Test
    void getAdmin() {
    }

    @Test
    void joinEvent() {
    }
}