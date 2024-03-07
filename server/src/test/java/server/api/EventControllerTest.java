package server.api;

import commons.Event;
import commons.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import server.service.EventService;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;


public class EventControllerTest {

    public Event event1;
    public Event event2;
    public User user1;
    public User user2;

    private TestEventRepository repo;

    private EventService service;

    private EventController sut;

    @BeforeEach
    public void setup() {
        repo = new TestEventRepository();
        service = new EventService(repo, null);
        sut = new EventController(service);

        user1 = new User("test user 1", "mail1");
        user2 = new User("test user 2", "mail2");
        event1 = new Event("event 1", user1);
        event2 = new Event("event 2", user2);
    }

    @Test
    public void getEvents() {
        List<Event> inputEvents = List.of(event1, event2);
        repo.saveAll(inputEvents);
        List<Event> events = sut.getEvents();
        assertEquals(inputEvents, events);
        assertTrue(repo.calledMethods.contains("findAll"));
    }

    @Test
    public void addEvent() {
        List<Event> inputEvents = List.of(event1, event2);
        sut.addEvent(event1);
        assertTrue(repo.calledMethods.contains("save"));
        sut.addEvent(event2);
        assertEquals(inputEvents, repo.findAll());
    }

    @Test
    public void getById() {
        sut.addEvent(event1);
        Event e = sut.getById(event1.getId()).getBody();
        assertTrue(repo.calledMethods.contains("findById"));
        assertEquals(e,event1);
    }

    @Test
    public void deleteEvent(){
        sut.addEvent(event1);
        List<Event> inputEvents = new ArrayList<>(List.of(event1));
        assertEquals(inputEvents, repo.findAll());
        sut.deleteEvent(event1.getId());
        assertTrue(repo.calledMethods.contains("existsById"));
        assertTrue(repo.calledMethods.contains("deleteById"));
        inputEvents.remove(event1);
        assertEquals(inputEvents,sut.getEvents());
    }

    @Test
    public void getParticipants(){
        sut.addEvent(event1);
        List<User> inputUsers = new ArrayList<>(List.of(user1));
        assertEquals(inputUsers,sut.getParticipants(event1.getId()));
    }

    @Test
    public void updateEvent(){
        sut.addEvent(event1);
        sut.updateEvent(event1.getId(),"changed title");
        assertEquals("changed title",sut.getById(event1.getId()).getBody().getTitle());
    }

}
