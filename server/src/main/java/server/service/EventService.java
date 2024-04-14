package server.service;

import java.util.LinkedList;
import java.util.List;
import java.util.Optional;

import commons.Debt;
import commons.Event;
import commons.Expense;
import commons.User;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import org.springframework.web.server.ResponseStatusException;
import server.database.EventRepository;

@Service
public class EventService {
    private final EventRepository repo;

    private final UserService userService;

    @Autowired
    public EventService(EventRepository repo, UserService userService) {
        this.repo = repo;
        this.userService = userService;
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
        System.out.println(e);
        e.generateNewInviteCode(8);
        repo.save(e);
        return e;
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

    @Transactional
    public Event updateEvent(long eventId, Event updatedEvent){
        Event event = getById(eventId);
        if (updatedEvent.getTitle() != null) event.setTitle(updatedEvent.getTitle());
        return event;
    }

    //does not work yet due to "Referential integrity constraint violation"
    @Transactional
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
    public User addParticipant(long eventId, long userId){
        Event event = getById(eventId);
        User user = userService.getUserById(userId);
        boolean success = event.addParticipant(user).isPresent();
        if (!success) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "User is already participating in this event"
            );
        }

        for (Expense e: event.getExpenses()){
            e.addDebt(new Debt(user));
        }

        return user;
    }

    @Transactional
    public User removeParticipant(long eventId, long userId){
        Event event = getById(eventId);
        User user = userService.getUserById(userId);

        boolean success = event.removeParticipant(user);
        if (!success) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "The user with id " + userId + " is not a participant in the event with id "
                            + eventId
            );
        }

        List<Expense> expenses = new LinkedList<>();
        for (Expense e: event.getExpenses()){
            if (e.getPayer().getName().equals(user.getName())){
                expenses.add(e);
            }

            Debt removed = null;
            for (Debt d: e.getDebts()){
                if (d.getUser().getName().equals(user.getName())){
                    removed = d;
                    break;
                }
            }

            e.removeDebt(removed);
        }

        event.getExpenses().removeAll(expenses);
        return user;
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
