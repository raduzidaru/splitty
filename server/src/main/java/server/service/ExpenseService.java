package server.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import server.database.ExpenseRepository;

@Service
public class ExpenseService {
    private final ExpenseRepository repo;

    @Autowired
    public ExpenseService(ExpenseRepository repo){
        this.repo = repo;
    }
}
