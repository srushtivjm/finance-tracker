package com.finance.financetracker.service;

import com.finance.financetracker.dto.MonthlySummary;
import com.finance.financetracker.entity.Transaction;
import com.finance.financetracker.repository.TransactionRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;

@Service
public class TransactionService {

    private final TransactionRepository repo;

    public TransactionService(TransactionRepository repo) {
        this.repo = repo;
    }

    public List<Transaction> getAll() {
        return repo.findAll();
    }

    public Transaction save(Transaction t) {
        return repo.save(t);
    }

    public Transaction getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }

    public Transaction update(Long id, Transaction updateTransaction) {
        Transaction existing = repo.findById(id).orElse(null);
        if (existing != null) {
            existing.setType(updateTransaction.getType());
            existing.setAmount(updateTransaction.getAmount());
            existing.setCategory(updateTransaction.getCategory());
            existing.setDescription(updateTransaction.getDescription());
            existing.setDate(updateTransaction.getDate());
            return repo.save(existing);
        }
        return null;
    }

    public double getTotalIncome() {
        return repo.findAll()
                .stream()
                .filter(t -> t.getType().equalsIgnoreCase("income"))
                .mapToDouble(Transaction::getAmount)
                .sum();
    }

    public double getTotalExpense() {
        return repo.findAll()
                .stream()
                .filter(t -> t.getType().equalsIgnoreCase("expense"))
                .mapToDouble(Transaction::getAmount)
                .sum();
    }

    public double getBalance() {
        return getTotalIncome() - getTotalExpense();
    }

    public List<Transaction> getByCategory(String category) {
        return repo.findByCategory(category);
    }

    public List<Transaction> getByDate(LocalDate date) {
        return repo.findByDate(date);
    }

    public List<Transaction> getByType(String type) {
        return repo.findByTypeIgnoreCase(type);
    }


    public MonthlySummary getMontlySummary(String month) {
        YearMonth yearMonth = YearMonth.parse(month);

        LocalDate start = yearMonth.atDay(1);
        LocalDate end = yearMonth.atEndOfMonth();

        List<Transaction> transactions = repo.findByDateBetween(start, end);
        double income = transactions.stream()
                .filter(t -> t.getType().equalsIgnoreCase("income"))
                .mapToDouble(Transaction::getAmount)
                .sum();

        double expense = transactions.stream()
                .filter(t -> t.getType().equalsIgnoreCase("expense"))
                .mapToDouble(Transaction::getAmount)
                .sum();

        double balance = income - expense;


        return new MonthlySummary(income, expense, balance);
    }

    public List<Transaction> search(String keyword) {
        return repo.findByDescriptionContainingIgnoreCase(keyword);
    }

    public List<Transaction> getRecentTransactions() {
        return repo.findTop5ByOrderByDateDesc();
    }

    public List<Transaction> sortByAmount() {
        return repo.findAllByOrderByAmountDesc();
    }

    public List<Transaction> sortByDate() {
        return repo.findAllByOrderByDateDesc();
    }

}
