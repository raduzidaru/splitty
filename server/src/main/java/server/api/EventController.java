package server.api;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

import commons.Event;
import commons.User;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.context.request.async.DeferredResult;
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
            @PathVariable("id") Long eventId
    ) {
        Event event = eventService.getById(eventId);
        return ResponseEntity.ok(event);
    }

    private Map<Object, Consumer<Event>> listeners = new HashMap<>();
    @GetMapping("/{id}/updates")
    public DeferredResult<ResponseEntity<Event>> getUpdates(@PathVariable("id") Long eventId){
        var noContent = ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        var res = new DeferredResult<ResponseEntity<Event>>(5000L,noContent);

        var key = new Object();
        listeners.put(key, e -> {
            if (e.getId().equals(eventId)) {
                res.setResult(ResponseEntity.ok(e));
            }
        });
        res.onCompletion(() -> {
            listeners.remove(key);
        });
        return res;
    }

    @PutMapping("/{id}")
    public ResponseEntity<Event> updateEvent(
            @PathVariable("id") Long eventId,
            @RequestBody Event updatedEvent){
        Event event = eventService.updateEvent(eventId, updatedEvent);
        listeners.forEach((k, l) -> l.accept(event));
        return ResponseEntity.ok(event);
    }

    //does not work yet due to "Referential integrity constraint violation"
    @DeleteMapping("/{id}")
    public ResponseEntity<Boolean> deleteEvent(
            @PathVariable("id") Long eventId
    ){
        eventService.deleteEvent(eventId);
        return ResponseEntity.ok(true);
    }

    @GetMapping("/{id}/users")
    public List<User> getParticipants(
            @PathVariable("id") Long eventId
    ) {
        return eventService.getParticipants(eventId);
    }

    @PostMapping("/{id}/users/{userId}")
    public User addParticipant(
            @PathVariable("id") Long eventId,
            @PathVariable("userId") Long userId
    ) {
        return eventService.addParticipant(eventId, userId);
    }

    @DeleteMapping("/{id}/users/{userId}")
    public User removeParticipant(
            @PathVariable("id") Long eventId,
            @PathVariable("userId") Long userId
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
            @PathVariable("id") Long eventId,
            @RequestParam(value = "length", required = false, defaultValue = "8") int length
    ) {
        return eventService.resetInviteCode(eventId, length);
    }

    @MessageMapping("/{event_id}/addUser") // app/{event1_id}/expenses
    @SendTo("/topic/{event_id}/addUser")
    public User addMessage(@DestinationVariable("event_id")Long eventId, Long userId){
        return addParticipant(eventId,userId);
    }

    @MessageMapping("/{event_id}/removeUser")
    @SendTo("/topic/{event_id}/removeUser")
    public User addMessage1(@DestinationVariable("event_id")Long eventId, Long userId){
        return eventService.removeParticipant(eventId, userId);
    }

    @MessageMapping("/deleteEvent")
    @SendTo("/topic/deleteEvent")
    public Event addMessageDeleteEvent(Event event) {
        deleteEvent(event.getId());
        return event;
    }

    @MessageMapping("/invite")
    @SendTo("/topic/invite")
    public Event addMessageNewCode(Long eventId){
        return resetInviteCode(eventId,8);
    }
}
