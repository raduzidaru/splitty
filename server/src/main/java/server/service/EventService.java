package server.service;

import commons.Event;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import server.database.EventRepository;

import java.util.List;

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
}
