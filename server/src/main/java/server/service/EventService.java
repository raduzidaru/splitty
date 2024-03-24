package server.service;

import java.util.List;
import java.util.Optional;

import commons.Event;
import commons.User;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import org.springframework.web.server.ResponseStatusException;
import server.database.EventRepository;
import server.database.UserRepository;

@Service
public class EventService {
    private final EventRepository repo;

    private final UserRepository userRepository;

    @Autowired
    public EventService(EventRepository repo, UserRepository userRepository) {
        this.repo = repo;
        this.userRepository = userRepository;
    }

    public List<Event> getEvents(){
        return repo.findAll();
    }

    public Event addEvent(Event e){
        if (e.getTitle() == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "No title provided"
            );
        }
        e.generateNewInviteCode(8);
        repo.save(e);
        return e;
    }

    public Optional<Event> getByCode(String code){
        return repo.findByInviteCode(code);
    }

    public Event getById(long id){
        if (id < 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Invalid ID"
            );
        }
        Optional<Event> event = repo.findById(id);
        if (event.isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "No event exists with ID " + id
            );
        }
        return event.get();
    }

    public Event getByInviteCode(String code){
        Optional<Event> event = repo.findByInviteCode(code);
        if (event.isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Unknown invite code " + code
            );
        }
        return event.get();
    }

    public User getUserById(long userId){
        if (userId < 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Invalid ID"
            );
        }
        Optional<User> user = userRepository.findById(userId);
        if (user.isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "No user exists with ID " + userId
            );
        }
        return user.get();
    }

    @Transactional
    public Event updateEvent(long eventId, String title){
        Event event = getById(eventId);
        if (title != null) event.setTitle(title);
        return event;
    }

    @Transactional
    public Event updateEvent(long eventId, Event event){
        Event e = getById(eventId);
        if (event.getTitle() == null){
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Event title should not be null"
            );
        }

        e.setTitle(event.getTitle());
        e.setInviteCode(event.getInviteCode());
        return e;
    }

    //does not work yet due to "Referential integrity constraint violation"
    public void deleteEvent(long eventId) {
        if (!repo.existsById(eventId)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "No event exists with ID " + eventId
            );
        }
        repo.deleteById(eventId);
    }

    @Transactional
    public Event addParticipant(long eventId, long userId){
        Event event = getById(eventId);
        User user = getUserById(userId);
        boolean success = event.addParticipant(user).isPresent();
        if (!success) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "User is already participating in this event"
            );
        }
        return event;
    }

    @Transactional
    public Event removeParticipant(long eventId, long userId){
        Event event = getById(eventId);
        User user = getUserById(userId);

        boolean success = event.removeParticipant(user);
        if (!success) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "The user with id " + userId + " is not a participant in the event with id "
                            + eventId
            );
        }

        return event;
    }

    public List<User> getParticipants(long eventId) {
        Event event = getById(eventId);
        return List.copyOf(event.getUsers());
    }

    public void setEvents(List<Event> events){
        if (events == null) return;

        repo.saveAll(events);
    }

    @Transactional
    public Event resetInviteCode(long eventId, int length) {
        if (length < 3 || length > 20) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Length must be between 3 and 20"
            );
        }
        Event event = getById(eventId);
        event.generateNewInviteCode(length);
        return event;
    }
}
