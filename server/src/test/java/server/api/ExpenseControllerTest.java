package server.api;

import org.junit.jupiter.api.BeforeEach;
import server.service.ExpenseService;

public class ExpenseControllerTest {
    
    private ExpenseService service;
    private ExpenseController sut;

    @BeforeEach
    public void setup(){
        service = new ExpenseService(new TestExpenseRepository(), new TestEventRepository());
        sut = new ExpenseController(service);
    }
}
