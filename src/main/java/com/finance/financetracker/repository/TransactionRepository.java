package com.finance.financetracker.repository;

import com.finance.financetracker.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    List<Transaction> findByCategory(String categoty);

    List<Transaction> findByDate(LocalDate date);

    List<Transaction> findByTypeIgnoreCase(String type);

    List<Transaction> findByDateBetween(LocalDate start, LocalDate end);

    List<Transaction> findByDescriptionContainingIgnoreCase(String keyword);

    List<Transaction> findTop5ByOrderByDateDesc();

    List<Transaction> findAllByOrderByAmountDesc();

    List<Transaction> findAllByOrderByDateDesc();
}
