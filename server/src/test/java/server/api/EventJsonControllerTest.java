package server.api;

import commons.Event;
import commons.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.core.io.Resource;
import server.service.EventService;

import java.io.*;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrowsExactly;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class EventJsonControllerTest {
    public Event event1;
    public Event event2;

    private TestEventRepository repo;

    private EventService service;

    private EventJsonController sut;
    private Resource resource;

    private final String json = """
                    [
                       {
                          "id":1,
                          "title":"event1",
                          "inviteCode":"0cmnYO4E",
                          "expenses":[
                            \s
                          ],
                          "users":[
                             {
                                "id":1,
                                "email":"mail2",
                                "name":"user2",
                                "bankDetails":null
                             },
                             {
                                "id":2,
                                "email":"mail1",
                                "name":"user1",
                                "bankDetails":null
                             }
                          ]
                       },
                       {
                          "id":2,
                          "title":"event2",
                          "inviteCode":"Z1M26zkt",
                          "expenses":[
                            \s
                          ],
                          "users":[
                             {
                                "id":1,
                                "email":"mail2",
                                "name":"user2",
                                "bankDetails":null
                             }
                          ]
                       }
                    ]
                """;

    @BeforeEach
    void setUp() {
        repo = new TestEventRepository();
        service = new EventService(repo, null);
        resource = mock(Resource.class);
        sut = new EventJsonController(service, resource);

        User user1 = new User("user1", "mail1");
        User user2 = new User("user2", "mail2");

        event1 = new Event("event1", user1);
        event1.addParticipant(user2);
        event2 = new Event("event2", user2);
    }

    @Test
    void dumpJSON() throws IOException {
        // TODO: add test code for the dump endpoint
    }

    @Test
    void parseWithMockTest() throws IOException {
        InputStream inputStream = new ByteArrayInputStream(json.getBytes());
        when(resource.getInputStream()).thenReturn(inputStream);

        sut.parseJSON();
        Optional<Event> resultEvent1 = repo.findById(1);
        Optional<Event> resultEvent2 = repo.findById(2);
        assertTrue(resultEvent1.isPresent());
        assertTrue(resultEvent2.isPresent());
        assertEquals(event1.getTitle(), resultEvent1.get().getTitle());
        assertEquals(event2.getTitle(), resultEvent2.get().getTitle());
        assertTrue(resultEvent1.get().getUsers().stream().anyMatch(u -> u.getName().equals("user1")));
        assertTrue(resultEvent1.get().getUsers().stream().anyMatch(u -> u.getName().equals("user2")));
        assertTrue(resultEvent2.get().getUsers().stream().anyMatch(u -> u.getName().equals("user2")));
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
