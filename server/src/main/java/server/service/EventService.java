package server.service;

import java.util.List;

import commons.Event;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import server.database.EventRepository;

@Service
public class EventService {
    private final EventRepository repo;

    @Autowired
    public EventService(EventRepository repo){
        this.repo = repo;
    }

    public List<Event> getEvents(){
        return repo.findAll();
    }

    public void addEvent(Event e){
        repo.save(e);
    }

    public ResponseEntity<Event> getByCode(String code){
        if (!repo.existsByInviteCode(code)){
            return ResponseEntity.badRequest().build();
        }

        return ResponseEntity.ok(repo.findByInviteCode(code));
    }

    public Event getById(long id){
        if (id < 0) {
            throw new IllegalStateException("Invalid id");
        } else if (!repo.existsById(id)){
            throw new IllegalStateException("The event with id " + id + " does not exist");
        }
        return repo.findById(id);
    }
    @Transactional
    public void updateEvent(long eventId, String title){
        if (!repo.existsById(eventId)){
            throw new IllegalStateException("The event with id " + eventId + " does not exist");
        }
        Event event = repo.findById(eventId);
        if (event.getTitle().equals(title)){
            throw new IllegalStateException("This event was already named " + title);
        }
        event.setTitle(title);
    }

    //does not work yet due to "Referential integrity constraint violation"
    public void deleteStudent(long eventId) {
        if (!repo.existsById(eventId)){
            throw new IllegalStateException("The event with id " + eventId + " does not exist");
        }
        repo.deleteById(eventId);
    }
}
