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

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        eventController = new EventController(eventService);

        user1 = new User("test user 1", "mail1");
        User user2 = new User("test user 2", "mail2");
        event1 = new Event("event 1");
        event1.setId(1L);
        event1.addParticipant(user1);
        event2 = new Event("event 2");
        event2.setId(2L);
        event2.addParticipant(user2);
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
        Long id = event1.getId();
        when(eventService.getById(id)).thenReturn(event1);

        Event result = eventController.getById(id).getBody();

        assertEquals(event1, result);
        verify(eventService, times(1)).getById(id);
    }

    @Test
    public void testDeleteEvent() {
        Long id = event1.getId();
        doNothing().when(eventService).deleteEvent(id);

        eventController.deleteEvent(id);

        verify(eventService, times(1)).deleteEvent(id);
    }

    @Test
    public void testGetParticipants() {
        Long id = event1.getId();
        List<User> users = new ArrayList<>(List.of(user1));

        when(eventService.getParticipants(id)).thenReturn(users);

        List<User> result = eventController.getParticipants(id);

        assertEquals(users, result);
        verify(eventService, times(1)).getParticipants(id);
    }

    @Test
    public void testUpdateEvent() {
        Long id = event1.getId();
        event1.setTitle(event2.getTitle());
        when(eventService.updateEvent(id, event2)).thenReturn(event1);

        Event result = eventController.updateEvent(id, event2).getBody();

        assertEquals(event1, result);
        verify(eventService, times(1)).updateEvent(id, event2);
    }
}
