package com.simha.expense_management.repository;

import com.simha.expense_management.entity.Expenses;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExpensesRepository  extends JpaRepository<Expenses,Long> {



}
