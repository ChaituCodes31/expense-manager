package com.example.expensemanager.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.expensemanager.model.Expense;
import com.example.expensemanager.service.ExpenseService;

@RestController
@RequestMapping("/expenses")
public class ExpenseController {

    @Autowired
    private ExpenseService expenseService;

    // CREATE
    @PostMapping
    public Expense addExpense(@RequestBody Expense expense) {
        return expenseService.saveExpense(expense);
    }

    // GET ALL
    @GetMapping
    public List<Expense> getAllExpenses() {
        return expenseService.getAllExpenses();
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String deleteExpense(@PathVariable Long id) {
        expenseService.deleteExpense(id);
        return "Deleted Successfully";
    }

    // UPDATE
    @PutMapping("/{id}")
    public Expense updateExpense(@PathVariable Long id, @RequestBody Expense expense) {
        return expenseService.updateExpense(id, expense);
    }

    // FILTER BY CATEGORY
    @GetMapping("/category/{category}")
    public List<Expense> getByCategory(@PathVariable String category) {
        return expenseService.getByCategory(category);
    }

    // FILTER BY TYPE
    @GetMapping("/type/{type}")
    public List<Expense> getByType(@PathVariable String type) {
        return expenseService.getByType(type);
    }

    // FILTER BY DATE
    @GetMapping("/date/{date}")
    public List<Expense> getByDate(@PathVariable String date) {
        return expenseService.getByDate(LocalDate.parse(date));
    }

    // TOTAL EXPENSE
    @GetMapping("/total-expense")
    public double totalExpense() {
        return expenseService.getTotalExpense();
    }

    // TOTAL INCOME
    @GetMapping("/total-income")
    public double totalIncome() {
        return expenseService.getTotalIncome();
    }

    // BALANCE
    @GetMapping("/balance")
    public double getBalance() {
        return expenseService.getBalance();
    }
}