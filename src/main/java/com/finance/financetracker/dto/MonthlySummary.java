package com.finance.financetracker.dto;

import lombok.Getter;

@Getter
public class MonthlySummary {
    private final double income;
    private final double expense;
    private final double balance;

    public MonthlySummary(double income, double expense, double balance) {
        this.income = income;
        this.expense = expense;
        this.balance = balance;
    }

}
