package server.api;

import commons.Event;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import server.database.EventRepository;
import server.database.UserRepository;
import server.service.EventService;
import server.service.UserService;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

public class EventServiceTest {

    @Mock
    private EventRepository eventRepository;

    @Mock
    private UserService userService;

    private EventService eventService;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        eventService = new EventService(eventRepository, userService);
    }

    @Test
    public void testGetEvents() {
        Event event1 = new Event("event1");
        Event event2 = new Event("event2");
        List<Event> events = Arrays.asList(event1, event2);

        when(eventRepository.findAll()).thenReturn(events);

        List<Event> result = eventService.getEvents();

        assertEquals(events, result);
        verify(eventRepository, times(1)).findAll();
    }

    // Todo: add tests for the other methods :)
}
