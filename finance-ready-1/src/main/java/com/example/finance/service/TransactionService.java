
package com.example.finance.service;

import com.example.finance.model.Transaction;
import com.example.finance.model.User;
import com.example.finance.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TransactionService {

    @Autowired
    private TransactionRepository repo;

    public Transaction save(Transaction t) {
        return repo.save(t);
    }

    public List<Transaction> getUserTransactions(User user) {
        return repo.findByUser(user);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
