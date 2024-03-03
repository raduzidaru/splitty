package server.api;

import commons.Event;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import server.service.EventService;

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
    public List<Event> dumpJSON(){
        return eventService.getEvents();
    }

    @PostMapping()
    public void parseJSON(@RequestBody List<Event> events){
        eventService.setEvents(events);
    }
}
