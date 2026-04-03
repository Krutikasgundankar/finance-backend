
package com.example.finance.controller;

import com.example.finance.model.Transaction;
import com.example.finance.model.User;
import com.example.finance.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/summary")
public class SummaryController {

    @Autowired
    private TransactionService service;

    @GetMapping("/{userId}")
    public String summary(@PathVariable Long userId) {
        User u = new User();
        u.setId(userId);
        List<Transaction> list = service.getUserTransactions(u);

        double income = 0, expense = 0;
        for (Transaction t : list) {
            if (t.getType().equalsIgnoreCase("CREDIT")) income += t.getAmount();
            else expense += t.getAmount();
        }
        return "Income: " + income + ", Expense: " + expense + ", Balance: " + (income - expense);
    }
}
