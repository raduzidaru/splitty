package server.Config;

import commons.Event;
import commons.Participant;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import server.database.EventRepository;

import java.util.List;

@Configuration
public class EventConfig {
    @Bean
    CommandLineRunner commandLineRunner(EventRepository repo){
        return args -> {
            Event a = new Event(
                    "test1",
                    new Participant(
                            "Nameadsa",
                            new Event()
                    )
            );
            Event b = new Event(
                    "this event is cooler than test1",
                    new Participant(
                            "John",
                            new Event()
                    )
            );

            repo.saveAll(List.of(a, b));
        };
    }
}
