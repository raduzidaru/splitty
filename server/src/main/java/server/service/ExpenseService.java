package server.service;

import commons.Expense;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import server.database.EventRepository;
import server.database.ExpenseRepository;

import java.util.List;
import java.util.Optional;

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

    public ResponseEntity<Expense> getExpense(Long expenseId){
        if (expenseRepo.existsById(expenseId)){
            Optional<Expense> e = expenseRepo.findById(expenseId);
            // we know it is present, but we may as well do a sanity check
            if (e.isPresent()) {
                return ResponseEntity.ok(e.get());
            }
        }

        throw new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "No expense exists with id " + expenseId
        );
    }

    public ResponseEntity<Boolean> createExpense(Long eventId, Expense expense){
        if (eventRepo.existsById(eventId)){
            Expense e = expenseRepo.save(expense);
            return ResponseEntity.ok(e.equals(expense));
        } else {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "No event exists with id " + eventId
            );
        }
    }

    @Transactional
    public ResponseEntity<Boolean> editExpense(Long eventId, Long expenseId,
                                               Expense newExpense){
        if (!eventRepo.existsById(eventId)){
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "No event exists with id " + eventId
            );
        }

        if (!expenseRepo.existsById(expenseId)){
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "No expense exists with id " + expenseId
            );
        }

        if (newExpense.getTitle() == null){
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Expenses with no title are not allowed"
            );
        }

        Optional<Expense> oe = expenseRepo.findById(expenseId);
        if (oe.isEmpty()){
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "No expense exists with id " + expenseId
            );
        }

        Expense oldExpense = oe.get();
        oldExpense.setAmount(newExpense.getAmount());
        oldExpense.setPayer(newExpense.getPayer());
        oldExpense.setTitle(newExpense.getTitle());
        oldExpense.setOwingParticipants(newExpense.getOwingParticipants());
        return ResponseEntity.ok(oldExpense.equals(newExpense));
    }
}
