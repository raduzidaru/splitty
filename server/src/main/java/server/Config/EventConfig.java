package server.Config;

import java.util.List;
import java.util.Optional;

import commons.Event;
import commons.Expense;
import commons.User;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import server.database.EventRepository;
import server.database.ExpenseRepository;

@Configuration
public class EventConfig {
    @Bean
    CommandLineRunner commandLineRunner(EventRepository eventRepo,
                                        ExpenseRepository expenseRepo){
        return args -> {
            User a = new User("user1", "mail1");
            User b = new User("user2", "mail2");
            User c = new User("user3", "mail3");

            Event e1 = new Event("event1", a);
            Event e2 = new Event("event2", b);
            e1.addParticipant(b);
            e1.addParticipant(c);

            Expense ex1 = new Expense("expense1", 2.0d, a, e1);
            Expense ex2 = new Expense("expense2", 2.5d, b, e1);

            eventRepo.saveAll(List.of(e1, e2));
            expenseRepo.saveAll(List.of(ex1, ex2));

            Optional<Event> e = eventRepo.findById(e1.getId());
        };
    }
}
