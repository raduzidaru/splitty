package server.api;

import commons.Event;
import org.springframework.web.bind.annotation.*;
import server.service.EventService;

import java.util.List;

@RestController
@RequestMapping("/api/v1/events")
public class EventController {

    public EventService eServ;
    public EventController(EventService eServ){
        this.eServ = eServ;
    }

    // later, this should only be allowed for the server admin
    // (this is the "see all events" functionality)
    @GetMapping("/admin")
    public List<Event> getEvents(){
        return eServ.getEvents();
    }

    @PostMapping()
    public void addEvent(@RequestBody Event e){
        eServ.addEvent(e);
    }
}
