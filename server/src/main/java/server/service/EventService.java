package server.service;

import java.util.List;

import commons.Event;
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

    public ResponseEntity<Event> getById(long id){
        if (id < 0 || !repo.existsById(id)) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.ok(repo.findById(id));
    }

    public void setEvents(List<Event> events){
        if (events == null) return;

        repo.saveAll(events);
    }
}
