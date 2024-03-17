package server.api;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import commons.Event;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpStatusCode;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import server.service.EventService;

import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/v1/eventjson")
public class EventJsonController {

    public EventService eventService;
    public Resource resourceFile;

    @Autowired
    public EventJsonController(EventService eventService, @Value("classpath:data/events.json") Resource resourceFile){
        this.eventService = eventService;
        this.resourceFile = resourceFile;
    }

    @GetMapping()
    @ResponseBody
    public List<Event> dumpJSON() throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        List<Event> events = eventService.getEvents();
        String json = mapper.writeValueAsString(events);

        // Write JSON string to file
        try (FileWriter writer = new FileWriter(resourceFile.getFile())) {
            writer.write(json);
            writer.close();
            System.out.println("JSON data successfully written to file: " + resourceFile.getFile().getPath());
        } catch (IOException e) {
            System.err.println("Error writing JSON data to file: " + e.getMessage());
            throw e; // Rethrow the exception to be handled by the caller
        }


        return events;
    }

    @PostMapping()
    public void parseJSON() throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        List<Event> events = mapper.readValue(resourceFile.getInputStream(), new TypeReference<List<Event>>(){});
        eventService.setEvents(events);
    }
}
