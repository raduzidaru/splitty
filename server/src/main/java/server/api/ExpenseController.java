package server.api;

import commons.Expense;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import server.service.ExpenseService;

import java.util.List;

@RestController
@RequestMapping("/api/v1/events/{event_id}")
public class ExpenseController {

    private ExpenseService expenseService;

    @Autowired
    public ExpenseController(ExpenseService expenseService){
        this.expenseService = expenseService;
    }

    // all expenses / all expense by tag
    @GetMapping("/expenses")
    public ResponseEntity<List<Expense>> getExpenses(@PathVariable("event_id") Long eventId){
        //TODO
        return null;
    }

    // expense by id
    @GetMapping("/expenses/{id}")
    public ResponseEntity<Expense> getExpenseById(){
        //TODO
        return null;
    }

    // create expense
    @PostMapping("/expenses")
    public ResponseEntity<Boolean> createExpense(){
        //TODO
        return null;
    }

    // edit expense
    @PutMapping("/expenses/{id}")
    public ResponseEntity<Boolean> editExpense(){
        //TODO
        return null;
    }

    // delete expense
    @DeleteMapping("/expenses/{id}")
    public ResponseEntity<Boolean> deleteExpense(){
        //TODO
        return null;
    }
}
