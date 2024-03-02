package server.api;

import java.util.List;

import commons.Event;
import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import server.service.EventService;

@RestController
@RequestMapping("/api/v1/events")
public class EventController {

    public EventService eventService;

    @Autowired
    public EventController(EventService eventService){
        this.eventService = eventService;
    }

    // later, this should only be allowed for the server admin
    // (this is the "see all events" functionality)
    @GetMapping("/admin")
    public List<Event> getEvents(){
        return eventService.getEvents();
    }

    // addEvent works but does not generate an inviteCode
    @PostMapping()
    public void addEvent(@RequestBody Event e){
        eventService.addEvent(e);
    }
    //TODO:
    // this will probably contain a form that the user completes
    // in order to make a new event
//    @GetMapping()
//    public String eventPage(){
//        return "TODO";
//    }

//    @GetMapping()
//    public ResponseEntity<Event> getByCode(@RequestParam(value = "code") String code) {
//        return eServ.getByCode(code);
//    }

    // this is more for debugging purposes, since we'll be
    // using codes instead of ids for our events
    // (subject to future change?)
    /*
    this doesn't currently work because the handler finds it ambiguous
    (either comment code and leave this in or other way around)
    */

    //Example localhost:8080/api/v1/events/1
    @GetMapping("/{id}")
    public Event getById(@PathVariable("id") long eventId) {
        return eventService.getById(eventId);
    }

    // Example: localhost:8080/api/v1/events/1?title=exampleUpdate
    @PutMapping("/{id}")
    public void updateEvent(@PathVariable("id") long eventId,
                            @RequestParam(required = true) String title){
        eventService.updateEvent(eventId,title);
    }

    //does not work yet due to "Referential integrity constraint violation"
    @DeleteMapping("/{id}")
    public void deleteEvent(@PathVariable("id") long eventId){
        eventService.deleteStudent(eventId);
    }

}
