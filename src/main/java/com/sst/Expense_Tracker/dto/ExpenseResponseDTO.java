package com.sst.Expense_Tracker.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class ExpenseResponseDTO {

    private Long id;
    private String title;
    private String category;
    private Double amount;
    private LocalDate expenseDate;

}
