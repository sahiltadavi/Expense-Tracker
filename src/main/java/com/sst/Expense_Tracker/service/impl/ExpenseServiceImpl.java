package com.sst.Expense_Tracker.service.impl;


import com.sst.Expense_Tracker.dto.ExpenseRequestDTO;
import com.sst.Expense_Tracker.dto.ExpenseResponseDTO;
import com.sst.Expense_Tracker.model.Expense;
import com.sst.Expense_Tracker.repository.ExpenseRepository;
import com.sst.Expense_Tracker.service.ExpenseService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor

public class ExpenseServiceImpl implements ExpenseService {

    private final ExpenseRepository repository;

    public ExpenseResponseDTO createExpense(ExpenseRequestDTO dto){
        Expense ex = new Expense(
                null,
                dto.getTitle(),
                dto.getCategory(),
                dto.getAmount(),
                dto.getExpenseDate()
        );
        repository.save(ex);
        return mapToDTO(ex);

    }

    @Override
    public List<ExpenseResponseDTO> getAllExpenses() {
        return repository.findAll()
                .stream()
                .map(this::mapToDTO)
                .toList();
    }

    @Override
    public ExpenseResponseDTO getExpenseById(Long id) {
        Expense expense =  repository.findById(id).
                orElseThrow(()-> new RuntimeException("Not Found"));
        return mapToDTO(expense);
    }

    @Override
    public ExpenseResponseDTO updateExpense(Long id, ExpenseRequestDTO dto) {
       Expense expense = repository.findById(id).
               orElseThrow(()-> new RuntimeException("Not Found"));
       expense.setTitle(dto.getTitle());
        expense.setCategory(dto.getTitle());
        expense.setAmount(dto.getAmount());
        expense.setExpenseDate(dto.getExpenseDate());

       repository.save(expense);
       return mapToDTO(expense);
    }

    @Override
    public void deleteExpense(Long id) {
    repository.deleteById(id);
    }


    private ExpenseResponseDTO mapToDTO(Expense expense) {
        return new ExpenseResponseDTO(
                expense.getId(),
                expense.getTitle(),
                expense.getCategory(),
                expense.getAmount(),
                expense.getExpenseDate()
        );
    }



}
