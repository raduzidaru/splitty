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

@Service
public class EventService {
    private final EventRepository repo;

    private final Object userRepository; //this needs to be UserRepository

    @Autowired
    public EventService(EventRepository repo, Object userRepository) {
        this.repo = repo;
        this.userRepository = userRepository;
    }

    public List<Event> getEvents(){
        return repo.findAll();
    }

    public Event addEvent(Event e){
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

    @Transactional
    public Event updateEvent(long eventId, String title){
        Event event = getById(eventId);
        if (event.getTitle().equals(title)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "This event is already named " + title
            );
        }
        event.setTitle(title);
        return event;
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

    public void addNewParticipant(long eventId, User user){
        if(!repo.existsById(eventId)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "No event exists with ID " + eventId
            );
        }
        if(userRepository.findByEmail().isPresent()){
            throw new IllegalStateException("This email is already taken!");
        }
        userRepository.save(user);
        repo.findById(eventId).ifPresent(event -> event.addParticipant(user));
    }

    public void removeParticipant(long userId, long eventId){
        if(!repo.existsById(eventId)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "No event exists with ID " + eventId
            );
        }
        if(!userRepository.existsById(userId)){
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "No user exists with ID " + userId
            );
        }
        repo.findById(eventId).ifPresent(event -> {
            if(!event.getUsers().contains(userRepository.getById(userId))){
                throw new IllegalStateException("The user with id " + userId +
                        " is not a participant in the event with id " + eventId);
            }else{
                event.removeParticipant(userRepository.getById(userId));
            }
        });
    }
}
