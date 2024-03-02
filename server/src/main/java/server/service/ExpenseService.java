package server.service;

import commons.Expense;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import server.database.EventRepository;
import server.database.ExpenseRepository;

import java.util.List;

@Service
public class ExpenseService {
    private final ExpenseRepository expenseRepo;
    private final EventRepository eventRepo;

    @Autowired
    public ExpenseService(ExpenseRepository expenseRepo, EventRepository eventRepo){
        this.expenseRepo = expenseRepo;
        this.eventRepo = eventRepo;
    }

    public ResponseEntity<List<Expense>> getExpenses(Long eventId, String tag){
        if (tag.isEmpty()) {
            if (eventRepo.existsById(eventId)) {
                return ResponseEntity.ok(expenseRepo.findAllByEventId(eventId));
            }

            return ResponseEntity.badRequest().build();
        } else {
            // TODO
            //  this is the case when tag is not empty
            //  but tags are not implemented yet
            return ResponseEntity.badRequest().build();
        }
    }
}
