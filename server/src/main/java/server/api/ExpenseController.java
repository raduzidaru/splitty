package server.api;

import commons.Expense;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.web.bind.annotation.*;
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
                                                 @RequestBody Expense expense){
        return expenseService.createExpense(eventId, expense);
    }

    // edit expense
    @PutMapping("/{id}")
    public Expense editExpense(@PathVariable("event_id") Long eventId,
                                               @PathVariable("id") Long expenseId,
                                               @RequestBody Expense newExpense){
        return expenseService.editExpense(eventId, expenseId, newExpense);
    }

    // delete expense
    @DeleteMapping("/{id}")
    public ResponseEntity<Expense> deleteExpense(@PathVariable("event_id") Long eventId,
                                                  @PathVariable("id") Long expenseId){
        return expenseService.deleteExpense(eventId, expenseId);
    }

    @MessageMapping("/{event1_id}/expenses") // app/{event1_id}/expenses
    @SendTo("/topic/{event1_id}/expenses")
    public Expense addMessage(@DestinationVariable("event1_id") Long eventId,
                              Expense e){ // the second parameter here causes trouble
        return expenseService.createExpense(eventId, e);
    }

    @MessageMapping("/{event2_id}/deleteExpense")
    @SendTo("/topic/{event2_id}/deleteExpense")
    public Expense addMessageDelete(@DestinationVariable("event2_id")Long eventId, Long expenseId){
        return expenseService.deleteExpense(eventId, expenseId).getBody();
    }

    @MessageMapping("/{event3_id}/expenseEdit/{expense_id}")
    @SendTo("/topic/{event3_id}/expenseEdit")
    public Expense addMessageEdit(@DestinationVariable("event3_id") Long eventId,
                              @DestinationVariable("expense_id") Long expenseId,
                              Expense e){ // the second parameter here causes trouble
        return expenseService.editExpense(eventId, expenseId, e);
    }
}
