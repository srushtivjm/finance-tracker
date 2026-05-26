package com.finance.financetracker.controller;


import com.finance.financetracker.dto.MonthlySummary;
import com.finance.financetracker.entity.Transaction;
import com.finance.financetracker.service.TransactionService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/transactions")
@Tag(name = "Transction APIs", description = "Finance Tracker APIs")
public class TransactionController {
    @Autowired
    private final TransactionService service;

    public TransactionController(TransactionService service) {
        this.service = service;
    }

    @GetMapping
    public List<Transaction> getAll() {
        return service.getAll();
    }

    @PostMapping
    public Transaction create(@Valid @RequestBody Transaction t) {
        return service.save(t);
    }

    @GetMapping("/{id}")
    public Transaction getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "Transaction Deleted Successfilly";
    }

    @PutMapping("/{id}")
    public Transaction update(@PathVariable Long id,
                              @RequestBody Transaction transaction) {
        return service.update(id, transaction);
    }

    @GetMapping("/income")
    public double getIncome() {
        return service.getTotalIncome();
    }

    @GetMapping("/expense")
    public double getExpanse() {
        return service.getTotalExpense();
    }

    @GetMapping("/balance")
    public double getBalance() {
        return service.getBalance();
    }

    @GetMapping("/category/{category}")
    public List<Transaction> getByCategory(@PathVariable String category) {
        return service.getByCategory(category);
    }

    @GetMapping("/date/{date}")
    public List<Transaction> getByDate(@PathVariable LocalDate date) {
        return service.getByDate(date);
    }

    @GetMapping("/type/{type}")
    public List<Transaction> getByType(@PathVariable String type) {
        return service.getByType(type);
    }

    @GetMapping("/month/{month}")
    public MonthlySummary getMonthlySummary(@PathVariable String month) {
        return service.getMontlySummary(month);
    }

    @GetMapping("/search/{keyword}")
    public List<Transaction> search(@PathVariable String keyword) {
        return service.search(keyword);
    }

    @GetMapping("/recent")
    public List<Transaction> getRecentTransaction() {
        return service.getRecentTransactions();
    }

    @GetMapping("/sort/amount")
    public List<Transaction> sortByAmount() {
        return service.sortByAmount();
    }

    @GetMapping("/sort/date")
    public List<Transaction> sortByDate() {
        return service.sortByDate();
    }
}
