package server.api;

import commons.Expense;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import server.service.ExpenseService;

import java.util.List;

@RestController
@RequestMapping("/api/v1/events/{event_id}/expenses")
public class ExpenseController {

    private final ExpenseService expenseService;

    @Autowired
    public ExpenseController(ExpenseService expenseService){
        this.expenseService = expenseService;
    }

    // all expenses / all expense by tag
    // tag being empty just returns all expenses

    //( maybe treat users as tags here to be able to
    // get expenses by user?)
    @GetMapping("")
    public ResponseEntity<List<Expense>> getExpenses(@PathVariable("event_id") Long eventId,
                                                    @RequestParam("tag") String tag){
        return expenseService.getExpenses(eventId, tag);
    }

    //used to retrieve all expenses of an event without the tag
    @GetMapping("/")
    public ResponseEntity<List<Expense>> getExpenses(@PathVariable("event_id") Long eventId){
        return expenseService.getExpenses(eventId, "");
    }

    // expense by id
    @GetMapping("/{id}")
    public ResponseEntity<Expense> getExpenseById(@PathVariable("event_id") Long eventId,
                                                  @PathVariable("id") Long expenseId){
        return expenseService.getExpense(eventId, expenseId);
    }

    // create expense
    // (should this instead create a new empty expense?)
    @PostMapping("")
    public Expense createExpense(@PathVariable("event_id") Long eventId,
                                                 Expense expense){
        return expenseService.createExpense(eventId, expense);
    }

    // edit expense
    @PutMapping("/{id}")
    public ResponseEntity<Boolean> editExpense(@PathVariable("event_id") Long eventId,
                                               @PathVariable("id") Long expenseId,
                                               Expense newExpense){
        return expenseService.editExpense(eventId, expenseId, newExpense);
    }

    // delete expense
    @DeleteMapping("/{id}")
    public ResponseEntity<Boolean> deleteExpense(@PathVariable("event_id") Long eventId,
                                                 @PathVariable("id") Long expenseId){
        return expenseService.deleteExpense(eventId, expenseId);
    }

    @MessageMapping("/{event1_id}/expenses") // app/{event1_id}/expenses
    @SendTo("/topic/{event1_id}/expenses")
    public Expense addMessage(@PathVariable("event1_id") Long eventId, Expense e){
        createExpense(eventId,e);
        return e;
    }
}
