package server.api;

import commons.Event;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import server.service.EventService;

import java.util.List;

@RestController
@RequestMapping("/api/v1/events")
public class EventController {

    public EventService eServ;

    @Autowired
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

    // this will probably contain a form that the user completes
    // in order to make a new event
    @GetMapping()
    public String eventPage(){
        return "TODO";
    }

    @GetMapping("/{code}")
    public ResponseEntity<Event> getByCode(@PathVariable("code") String code) {
        return eServ.getByCode(code);
    }

    // this is more for debugging purposes, since we'll be
    // using codes instead of ids for our events
    // (subject to future change?)
    /*
    this doesn't currently work because the handler finds it ambiguous
    (either comment code and leave this in or other way around)
    */
//    @GetMapping("/{id}")
//    public ResponseEntity<Event> getById(@PathVariable("id") long id) {
//        return eServ.getById(id);
//    }
}
