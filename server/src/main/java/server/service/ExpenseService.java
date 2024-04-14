package server.service;

import commons.Event;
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
                return ResponseEntity.ok(eventRepo.findById(eventId).get().getExpenses());
            }

            return ResponseEntity.badRequest().build();
        } else {
            // TODO
            //  this is the case when tag is not empty
            //  but tags are not implemented yet
            System.out.println("TAGS NOT IMPLEMENTED");
            return ResponseEntity.badRequest().build();
        }
    }

    public ResponseEntity<Expense> getExpense(Long eventId, Long expenseId){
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

        Optional<Expense> e = expenseRepo.findById(expenseId);
        // we know it is present, but we may as well do a sanity check
        if (e.isPresent()) {
            return ResponseEntity.ok(e.get());
        }

        throw new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "No expense exists with id " + expenseId
        );
    }

    // should this method return the newly created expense?
    public Expense createExpense(Long eventId, Expense expense){
        Optional<Event> event = eventRepo.findById(eventId);
        if (event.isPresent()){
            Event e = event.get();
            e.addExpense(expense);
            eventRepo.save(e);
            return expense;
        } else {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "No event exists with id " + eventId
            );
        }
    }

    // should this method return the new Expense?
    @Transactional
    public Expense editExpense(Long eventId, Long expenseId,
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

        // title should not be null, other fields can be I think
        if (newExpense.getTitle() == null){
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Expenses with no title are not allowed"
            );
        }

        Optional<Expense> oe = expenseRepo.findById(expenseId);
        // sanity check
        if (oe.isEmpty()){
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "No expense exists with id " + expenseId
            );
        }

        // in the context of a transaction, to update the attributes of a specific entity
        // we only need to find it and then change the fields;
        // after the transaction, the changes are automatically flushed to the db
        Expense oldExpense = oe.get();
        oldExpense.setAmount(newExpense.getAmount());
        oldExpense.setPayer(newExpense.getPayer());
        oldExpense.setTitle(newExpense.getTitle());
        oldExpense.setDebts(newExpense.getDebts());
        return oldExpense;
    }

    @Transactional
    public ResponseEntity<Expense> deleteExpense(Long eventId, Long expenseId){
        if (!eventRepo.existsById(eventId)){
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "No event exists with id " + eventId
            );
        }

        if (!expenseRepo.existsById(expenseId)){
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Cannot delete expense that doesn't exist. No " +
                            "expense with id " + expenseId + " found"
            );
        }

        Event event = eventRepo.findById(eventId).get();
        Optional<Expense> e = expenseRepo.findById(expenseId);
        event.removeExpense(e.get());
        return ResponseEntity.ok(e.get());
    }
}
