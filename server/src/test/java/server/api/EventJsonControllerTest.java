package server.api;

import commons.Event;
import commons.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.core.io.Resource;
import server.service.EventService;

import java.io.*;
import java.util.List;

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

        event1 = new Event("event1", user2);
        event1.addParticipant(user1);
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
        List<Event> inputEvents = List.of(event1, event2);

        sut.parseJSON();
        assertNotNull(repo.existsById(3));
        assertNotNull(repo.existsById(4));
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
