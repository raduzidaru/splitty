package server.api;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import commons.Event;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;
import org.springframework.web.bind.annotation.*;
import server.service.EventService;

import java.io.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/eventjson")
public class EventJsonController {

    public EventService eventService;
    public Resource resourceFile;

    @Autowired
    public EventJsonController(
            EventService eventService,
            @Value("classpath:data/events.json") Resource resourceFile
    ) {
        this.eventService = eventService;
        this.resourceFile = resourceFile;
    }

    @GetMapping()
    @ResponseBody
    public List<Event> dumpJSON() throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        List<Event> events = eventService.getEvents();
        String json = mapper.writeValueAsString(events);

        try (OutputStream outputStream = new FileOutputStream(resourceFile.getFile())) {
            outputStream.write(json.getBytes());
            outputStream.close();
            System.out.println("JSON written to: " + resourceFile.getFile().getPath());
        } catch (IOException e) {
            System.err.println("Error writing JSON data to file: " + e.getMessage());
            throw e; // rethrow exception to Spring boot can show/handle it
        }

        return events;
    }

    @PostMapping()
    public void parseJSON() throws IOException {
        if (resourceFile == null) {
            throw new IOException("Resource file not found");
        }
        InputStream data = resourceFile.getInputStream();
        if (data.available() == 0) {
            throw new IOException("Resource file input stream empty");
        }

        ObjectMapper mapper = new ObjectMapper();
        List<Event> events = mapper.readValue(data, new TypeReference<List<Event>>(){});
        eventService.setEvents(events);
    }
}
