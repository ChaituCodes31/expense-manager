package com.example.expensemanager.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.expensemanager.model.Expense;

import java.time.LocalDate;
import java.util.List;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {

    List<Expense> findByCategory(String category);

    List<Expense> findByType(String type);

    List<Expense> findByDate(LocalDate date);
}