
package com.example.finance.controller;

import com.example.finance.model.Transaction;
import com.example.finance.model.User;
import com.example.finance.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/transactions")
public class TransactionController {

    @Autowired
    private TransactionService service;

    @PostMapping("/{userId}")
    public Transaction add(@PathVariable Long userId, @RequestBody Transaction t) {
        User u = new User();
        u.setId(userId);
        t.setUser(u);
        return service.save(t);
    }

    @GetMapping("/{userId}")
    public List<Transaction> get(@PathVariable Long userId) {
        User u = new User();
        u.setId(userId);
        return service.getUserTransactions(u);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "Deleted";
    }
}
