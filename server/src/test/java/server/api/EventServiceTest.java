package server.api;

import commons.Event;
import commons.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import server.database.EventRepository;
import server.database.UserRepository;
import server.service.EventService;
import server.service.UserService;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

public class EventServiceTest {

    @Mock
    private EventRepository eventRepository;

    @Mock
    private UserRepository userRepository;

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

    @Test
    public void testAddEvent() {
        Event event1 = new Event("event1");

        when(eventRepository.save(event1)).thenReturn(event1);

        Event result = eventService.addEvent(event1);

        assertEquals(event1, result);
        verify(eventRepository, times(1)).save(event1);
    }

    @Test
    public void testGetByCode() {
        Event event1 = new Event("event1");
        when(eventRepository.findByInviteCode(event1.getInviteCode())).thenReturn(Optional.of(event1));

        Event result = eventService.getByInviteCode(event1.getInviteCode());

        assertEquals(event1, result);
        verify(eventRepository, times(1)).findByInviteCode(event1.getInviteCode());
    }

    @Test
    public void testGetById() {
        Event event1 = new Event("event1");
        event1.setId(1L);
        when(eventRepository.findById(1L)).thenReturn(Optional.of(event1));

        Event result = eventService.getById(1L);

        assertEquals(event1, result);
        verify(eventRepository, times(1)).findById(1L);
    }

//    @Test
//    public void testUpdateEvent() {
//        Event event1 = new Event("event1");
//        event1.setId(1L);
//        when(eventRepository.findById(1L)).thenReturn(Optional.of(event1));
//        when(eventService.getById(1L)).thenReturn(event1);
//        event1.setTitle("event2");
//        when(eventService.updateEvent(1L,"event2")).thenReturn(event1);
//
//        Event result = eventService.updateEvent(1L,"event2");
//
//        assertEquals(event1, result);
//    }

    @Test
    public void testDeleteEvent() {
        Event event1 = new Event("event1");
        event1.setId(1L);
        when(eventRepository.existsById(1L)).thenReturn(true);
        doNothing().when(eventRepository).deleteById(1L);
        eventService.deleteEvent(1L);
        when(eventRepository.existsById(1L)).thenReturn(false);

        verify(eventRepository, times(1)).existsById(1L);
        verify(eventRepository, times(1)).deleteById(1L);
    }

//    @Test
//    public void testAddParticipant() {
//        Event event1 = new Event("event1");
//        User user1 = new User("user1","mail1");
//
//        when(eventRepository.findById(1L)).thenReturn(Optional.of(event1));
//        when(userService.getUserById(1L)).thenReturn(user1);
//
//        when(eventService.addParticipant(1L, 1L)).thenReturn(event1);
//        event1.addParticipant(user1);
//        Event result = eventService.addParticipant(1L, 1L);
//
//        assertEquals(event1, result);
//    }


}