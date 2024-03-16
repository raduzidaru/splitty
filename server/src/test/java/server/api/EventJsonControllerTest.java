package server.api;

import commons.Event;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.core.io.Resource;
import server.service.EventService;

import java.io.*;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

class EventJsonControllerTest {

    @Mock
    private Resource resource;

    @Mock
    private EventService eventService;

    @InjectMocks
    private EventJsonController eventJsonController;

    @Test
    void dumpJSON() throws IOException {
        String json = """
            [
                {
                  "id": 3,
                  "title": "event1",
                  "inviteCode": "aQz1ChLA",
                  "expenses": [],
                  "users": [

                  ]
                },
                {
                  "id": 4,
                  "title": "event2",
                  "inviteCode": "YMYCLluQ",
                  "expenses": [],
                  "users": [

                  ]
                }
             ]
             """;
        InputStream inputStream = new ByteArrayInputStream(json.getBytes());
        when(resource.getInputStream()).thenReturn(inputStream);

        List<Event> events = eventJsonController.dumpJSON(resource);

        assertEquals(1, events.size());
        assertEquals("event 1", events.get(0).getTitle());
    }

    @Test
    void parseJSON() throws IOException {
        String json = """
            [
                {
                  "id": 3,
                  "title": "event1",
                  "inviteCode": "aQz1ChLA",
                  "expenses": [],
                  "users": [

                  ]
                },
                {
                  "id": 4,
                  "title": "event2",
                  "inviteCode": "YMYCLluQ",
                  "expenses": [],
                  "users": [

                  ]
                }
            ]
            """;
        InputStream inputStream = new ByteArrayInputStream(json.getBytes());
        when(resource.getInputStream()).thenReturn(inputStream);

        eventJsonController.parseJSON(resource);
    }
}
