package server.api;

import commons.Event;
import commons.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import server.service.EventService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;


public class EventJsonServiceTest {

    public Event event1;
    public Event event2;

    private TestEventRepository repo;

    private EventService service;

    private EventJsonController sut;

    @BeforeEach
    public void setup() {
        repo = new TestEventRepository();
        service = new EventService(repo, null);
        sut = new EventJsonController(service);

        User user1 = new User("test user 1", "mail1");
        User user2 = new User("test user 2", "mail2");
        event1 = new Event("event 1", user1);
        event2 = new Event("event 2", user2);
    }

    @Test
    public void getEvents() {
        List<Event> inputEvents = List.of(event1, event2);
        repo.saveAll(inputEvents);
        List<Event> events = service.getEvents();
        assertEquals(inputEvents, events);
        assertTrue(repo.calledMethods.contains("findAll"));
    }

    @Test
    public void setEvents() {
        List<Event> inputEvents = List.of(event1, event2);
        service.setEvents(inputEvents);
        assertTrue(repo.calledMethods.contains("saveAll"));
        assertEquals(inputEvents, repo.findAll());
    }
}
