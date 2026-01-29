package com.sst.Expense_Tracker.repository;

import com.sst.Expense_Tracker.model.Expense;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {

}
