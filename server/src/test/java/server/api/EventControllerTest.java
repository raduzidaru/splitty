package server.api;

import commons.Event;
import commons.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import server.service.EventService;

import java.util.*;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

public class EventControllerTest {

    @Mock
    private EventService eventService;

    private EventController eventController;

    private Event event1;
    private Event event2;

    private User user1;
    private User user2;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        eventController = new EventController(eventService);

        user1 = new User("test user 1", "mail1");
        user2 = new User("test user 2", "mail2");
        event1 = new Event("event 1", user1);
        event2 = new Event("event 2", user2);
    }

    @Test
    public void testGetEvents() {
        List<Event> events = Arrays.asList(event1, event2);

        when(eventService.getEvents()).thenReturn(events);

        List<Event> result = eventController.getEvents();

        assertEquals(events, result);
        verify(eventService, times(1)).getEvents();
    }

    @Test
    public void testAddEvent() {
        when(eventService.addEvent(event1)).thenReturn(event1);

        Event result = eventController.addEvent(event1).getBody();

        assertEquals(event1, result);
        verify(eventService, times(1)).addEvent(event1);
    }

    @Test
    public void testGetById() {
        when(eventService.getById(event1.getId())).thenReturn(event1);

        Event result = eventController.getById(event1.getId()).getBody();

        assertEquals(event1, result);
        verify(eventService, times(1)).getById(event1.getId());
    }

    @Test
    public void testDeleteEvent() {
        doNothing().when(eventService).deleteEvent(event1.getId());

        eventController.deleteEvent(event1.getId());

        verify(eventService, times(1)).deleteEvent(event1.getId());
    }

    @Test
    public void testGetParticipants() {
        List<User> users = new ArrayList<>(List.of(user1));

        when(eventService.getParticipants(event1.getId())).thenReturn(users);

        List<User> result = eventController.getParticipants(event1.getId());

        assertEquals(users, result);
        verify(eventService, times(1)).getParticipants(event1.getId());
    }

    @Test
    public void testUpdateEvent() {
        when(eventService.updateEvent(event1.getId(), "changed title")).thenReturn(event1);

        Event result = eventController.updateEvent(event1.getId(), "changed title").getBody();

        assertEquals(event1, result);
        verify(eventService, times(1)).updateEvent(event1.getId(), "changed title");
    }
}
