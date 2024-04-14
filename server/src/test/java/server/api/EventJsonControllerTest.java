package server.api;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import commons.Event;
import commons.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.springframework.core.io.Resource;
import server.database.EventRepository;
import server.service.EventService;

import java.io.*;
import java.nio.file.Files;
import java.util.*;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrowsExactly;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;

class EventJsonControllerTest {
    public Event event1;
    public Event event2;

    @Mock
    private EventRepository repo;

    @Mock
    private EventService service;

    private EventJsonController sut;

    @Mock
    private Resource resource;

    private String json;

    @BeforeEach
    void setUp() throws JsonProcessingException {
        MockitoAnnotations.openMocks(this);
        sut = new EventJsonController(service, resource);

        User user1 = new User("user1", "mail1");
        User user2 = new User("user2", "mail2");

        event1 = new Event("event1");
        event1.addParticipant(user1);
        event1.addParticipant(user2);
        event2 = new Event("event2");
        event2.addParticipant(user2);

        List<Event> events = Arrays.asList(event1, event2);
        ObjectMapper mapper = new ObjectMapper();
        json = mapper.writeValueAsString(events);
    }

    @Test
    void dumpWithMockTest() throws IOException {
        when(service.getEvents()).thenReturn(Arrays.asList(event1, event2));
        File tempFile = File.createTempFile("test", ".json");
        when(resource.getFile()).thenReturn(tempFile);

        List<Event> result = sut.dumpJSON();

        verify(service, times(1)).getEvents();
        assertEquals(Arrays.asList(event1, event2), result);

        String fileContent = new String(Files.readAllBytes(tempFile.toPath()));
        assertEquals(json, fileContent);
        tempFile.delete();
    }

    @Test
    void parseWithMockTest() throws IOException {
        InputStream inputStream = new ByteArrayInputStream(json.getBytes());
        when(resource.getInputStream()).thenReturn(inputStream);
        sut.parseJSON();

        ArgumentCaptor<List<Event>> captor = ArgumentCaptor.forClass(List.class);
        verify(service, times(1)).setEvents(captor.capture());
        List<Event> capturedEvents = captor.getValue();

        assertEquals(2, capturedEvents.size());
        assertTrue(capturedEvents.containsAll(Arrays.asList(event1, event2)));
    }

    @Test
    void parseWithEmptyTest() throws IOException {
        InputStream inputStream = new ByteArrayInputStream(new byte[]{});
        when(resource.getInputStream()).thenReturn(inputStream);
        Exception exception = assertThrowsExactly(IOException.class, sut::parseJSON);
        assertEquals("Resource file input stream empty", exception.getMessage());
    }

    @Test
    void parseJSONWithNullResourceFile() {
        EventService eventService = mock(EventService.class);
        EventJsonController controller = new EventJsonController(eventService, null);

        Exception exception = assertThrowsExactly(IOException.class, controller::parseJSON);
        assertEquals("Resource file not found", exception.getMessage());
    }
}
