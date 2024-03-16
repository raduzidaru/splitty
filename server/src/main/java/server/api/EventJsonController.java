package server.api;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import commons.Event;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import server.service.EventService;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/v1/eventjson")
public class EventJsonController {

    public EventService eventService;

    @Autowired
    public EventJsonController(EventService eventService){
        this.eventService = eventService;
    }

    // this will probably contain a form that the user completes
    // in order to make a new event
    @GetMapping()
    @ResponseBody
    @Value("classpath:data/events.json")
    public List<Event> dumpJSON(Resource resourceFile) throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        List<Event> events = mapper.readValue(resourceFile.getInputStream(), new TypeReference<List<Event>>(){});
        return events;
    }

    @PostMapping()
    @Value("classpath:data/events.json")
    public void parseJSON(Resource resourceFile) throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        List<Event> events = mapper.readValue(resourceFile.getInputStream(), new TypeReference<List<Event>>(){});
        eventService.setEvents(events);
    }
}
