package server.api;

import java.util.List;
import java.util.Optional;

import commons.Event;
import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;

import org.springframework.http.ResponseEntity;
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
    @GetMapping()
    public List<Event> getEvents(){
        return eventService.getEvents();
    }

    // addEvent works but does not generate an inviteCode
    @PostMapping()
    public Event addEvent(
            @RequestBody Event e
    ){
        return eventService.addEvent(e);
    }

    //TODO:
    // this will probably contain a form that the user completes
    // in order to make a new event
//    @GetMapping()
//    public String eventPage(){
//        return "TODO";
//    }

    //Example localhost:8080/api/v1/events/1
    @GetMapping("/{id}")
    public ResponseEntity<Event> getById(
            @PathVariable("id") long eventId
    ) {
        Optional<Event> event = eventService.getById(eventId);
        return ResponseEntity.of(event);
    }

    // Example: localhost:8080/api/v1/events/1?title=exampleUpdate
    @PutMapping("/{id}")
    public ResponseEntity<Event> updateEvent(
            @PathVariable("id") long eventId,
            @RequestParam(required = true) String title
    ){
        Optional<Event> event = eventService.updateEvent(eventId, title);
        return ResponseEntity.of(event);
    }

    //does not work yet due to "Referential integrity constraint violation"
    @DeleteMapping("/{id}")
    public ResponseEntity<Boolean> deleteEvent(@PathVariable("id") long eventId){
        boolean success = eventService.deleteStudent(eventId);
        if (!success) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(true);
    }

}
