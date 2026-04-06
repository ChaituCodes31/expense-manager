package com.example.expensemanager.service;

import com.example.expensemanager.model.Expense;
import com.example.expensemanager.repository.ExpenseRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class ExpenseService {

    @Autowired
    private ExpenseRepository expenseRepository;

    // 🔹 CREATE
    public Expense saveExpense(Expense expense) {
        return expenseRepository.save(expense);
    }

    // 🔹 GET ALL
    public List<Expense> getAllExpenses() {
        return expenseRepository.findAll();
    }

    // 🔹 DELETE
    public void deleteExpense(Long id) {
        expenseRepository.deleteById(id);
    }

    // 🔹 UPDATE
    public Expense updateExpense(Long id, Expense newExpense) {
        Expense existing = expenseRepository.findById(id).orElse(null);

        if (existing != null) {
            existing.setTitle(newExpense.getTitle());
            existing.setAmount(newExpense.getAmount());
            existing.setCategory(newExpense.getCategory());
            existing.setType(newExpense.getType());
            existing.setDate(newExpense.getDate());

            return expenseRepository.save(existing);
        }

        return null;
    }

    // 🔹 FILTER METHODS
    public List<Expense> getByCategory(String category) {
        return expenseRepository.findByCategory(category);
    }

    public List<Expense> getByType(String type) {
        return expenseRepository.findByType(type);
    }

    public List<Expense> getByDate(LocalDate date) {
        return expenseRepository.findByDate(date);
    }

    // 🔥 TOTAL EXPENSE
    
    
    public double getTotalExpense() {
        return expenseRepository.findAll()
                .stream()
                .filter(e -> "expense".equalsIgnoreCase(e.getType()))
                .mapToDouble(Expense::getAmount)
                .sum();
    }

    // 🔥 TOTAL INCOME
    
    public double getTotalIncome() {
        return expenseRepository.findAll()
                .stream()
                .filter(e -> "income".equalsIgnoreCase(e.getType()))
                .mapToDouble(Expense::getAmount)
                .sum();
    }

    

    // 🔥 BALANCE
    public double getBalance() {
        return getTotalIncome() - getTotalExpense();
    }
    
}