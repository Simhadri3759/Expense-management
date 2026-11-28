package com.simha.expense_management.controller;

import com.simha.expense_management.entity.Expenses;
import com.simha.expense_management.repository.ExpensesRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("api/expenses")
public class ExpensesController {
    private final ExpensesRepository repository;

    public ExpensesController(ExpensesRepository repository) {
        this.repository=repository;
    }

    @GetMapping
    public List<Expenses> getExpenses(){
        return repository.findAll();
    }


}
