package server.api;

import java.util.List;

import commons.Event;
import commons.User;
import org.springframework.beans.factory.annotation.Autowired;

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
    public ResponseEntity<Event> addEvent(
            @RequestBody Event e
    ){
        Event event = eventService.addEvent(e);
        return ResponseEntity.ok(event);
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
        Event event = eventService.getById(eventId);
        return ResponseEntity.ok(event);
    }

    // Example: localhost:8080/api/v1/events/1?title=exampleUpdate
    @PutMapping("/{id}")
    public ResponseEntity<Event> updateEvent(
            @PathVariable("id") long eventId,
            @RequestParam(required = false) String title
    ){
        Event event = eventService.updateEvent(eventId, title);
        return ResponseEntity.ok(event);
    }

    @PutMapping("/{id}/")
    public ResponseEntity<Event> updateEvent(@PathVariable("id") long eventId,
                                             @RequestBody Event event){
        Event e = eventService.updateEvent(eventId, event);
        return ResponseEntity.ok(e);
    }

    //does not work yet due to "Referential integrity constraint violation"
    @DeleteMapping("/{id}")
    public ResponseEntity<Boolean> deleteEvent(
            @PathVariable("id") long eventId
    ){
        eventService.deleteEvent(eventId);
        return ResponseEntity.ok(true);
    }

    @GetMapping("/{id}/users")
    public List<User> getParticipants(
            @PathVariable("id") long eventId
    ) {
        return eventService.getParticipants(eventId);
    }

    @PostMapping("/{id}/users/{userId}")
    public Event addParticipant(
            @PathVariable("id") long eventId,
            @PathVariable("userId") long userId
    ) {
        return eventService.addParticipant(eventId, userId);
    }

    @DeleteMapping("/{id}/users/{userId}")
    public Event removeParticipant(
            @PathVariable("id") long eventId,
            @PathVariable("userId") long userId
    ) {
        return eventService.removeParticipant(eventId, userId);
    }

    @GetMapping("/invite/{code}")
    public Event getEventByInviteCode(
            @PathVariable("code") String inviteCode
    ) {
        return eventService.getByInviteCode(inviteCode);
    }

    @PutMapping("/{id}/invite")
    public Event resetInviteCode(
            @PathVariable("id") long eventId,
            @RequestParam(value = "length", required = false, defaultValue = "8") int length
    ) {
        return eventService.resetInviteCode(eventId, length);
    }
}
