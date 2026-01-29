package com.sst.Expense_Tracker.service;

import com.sst.Expense_Tracker.dto.ExpenseRequestDTO;
import com.sst.Expense_Tracker.dto.ExpenseResponseDTO;

import java.util.List;

public interface ExpenseService {

  ExpenseResponseDTO createExpense(ExpenseRequestDTO dto);
  List<ExpenseResponseDTO> getAllExpenses();
  ExpenseResponseDTO getExpenseById(Long id);
  ExpenseResponseDTO updateExpense(Long id , ExpenseRequestDTO dto);
  void deleteExpense(Long id);
}
