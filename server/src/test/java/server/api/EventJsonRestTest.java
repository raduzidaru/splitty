package server.api;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import commons.Event;
import commons.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.core.io.Resource;
import org.springframework.test.web.servlet.MockMvc;
import server.service.EventService;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.InputStream;
import java.util.*;

@WebMvcTest(EventJsonController.class)
class EventJsonRestTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private EventService service;

    @MockBean
    private Resource resource;

    public Event event1;
    public Event event2;

    private String json;

    @BeforeEach
    void setUp() throws JsonProcessingException {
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
    void dumpJsonRestTest() throws Exception {
        when(service.getEvents()).thenReturn(Arrays.asList(event1, event2));

        InputStream inputStream = new ByteArrayInputStream("[]".getBytes());
        when(resource.getInputStream()).thenReturn(inputStream);

        File tempFile = File.createTempFile("test", ".json");
        when(resource.getFile()).thenReturn(tempFile);

        this.mockMvc.perform(get("/api/v1/eventjson"))
                .andDo(print())
                .andExpect(status().isOk()).andExpect(
                    result -> {
                        // Assert the actual returned JSON
                        String content = result.getResponse().getContentAsString();
                        List<Event> events = new ObjectMapper()
                                .readValue(content, new TypeReference<List<Event>>(){});
                        assertEquals(2, events.size());
                        assertTrue(events.contains(event1));
                        assertTrue(events.contains(event2));
                    });

        tempFile.delete();
    }

    // Test empty
    @Test
    void dumpJsonEmptyRestTest() throws Exception {
        when(service.getEvents()).thenReturn(Collections.emptyList());

        InputStream inputStream = new ByteArrayInputStream("[]".getBytes());
        when(resource.getInputStream()).thenReturn(inputStream);

        File tempFile = File.createTempFile("test", ".json");
        when(resource.getFile()).thenReturn(tempFile);

        this.mockMvc.perform(get("/api/v1/eventjson"))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(result -> {
                    // Assert the actual returned JSON
                    String content = result.getResponse().getContentAsString();
                    assertEquals("[]", content);
                });

        tempFile.delete();
    }
}
