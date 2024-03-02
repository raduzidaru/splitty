package server.service;

import java.util.List;
import java.util.Optional;

import commons.Event;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import server.database.EventRepository;

@Service
public class EventService {
    private final EventRepository repo;

    @Autowired
    public EventService(EventRepository repo) {
        this.repo = repo;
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

    public Optional<Event> getById(long id){
        if (id < 0) {
            throw new IllegalStateException("Invalid id");
        }
        return repo.findById(id);
    }

    @Transactional
    public Optional<Event> updateEvent(long eventId, String title){
        Optional<Event> event = getById(eventId);
        if (event.isPresent()) {
            if (event.get().getTitle().equals(title)) {
                throw new IllegalStateException("This event was already named " + title);
            }
            event.get().setTitle(title);
        }
        return event;
    }

    //does not work yet due to "Referential integrity constraint violation"
    public boolean deleteStudent(long eventId) {
        if (!repo.existsById(eventId)){
            return false;
        }
        repo.deleteById(eventId);
        return true;
    }
}
