package com.sst.Expense_Tracker.controller;

import com.sst.Expense_Tracker.dto.ExpenseRequestDTO;
import com.sst.Expense_Tracker.dto.ExpenseResponseDTO;
import com.sst.Expense_Tracker.service.ExpenseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class ExpenseController {
    private final ExpenseService service;
    //create
    @PostMapping
    public ResponseEntity<ExpenseResponseDTO> create(@Valid @RequestBody ExpenseRequestDTO dto){
        return ResponseEntity.ok(service.createExpense(dto));
    }

    //update
    @GetMapping
    public ResponseEntity<List<ExpenseResponseDTO>> getAll(){
        return  ResponseEntity.ok(service.getAllExpenses());
    }
    //getById
    @GetMapping("/{id}")
    public ResponseEntity<ExpenseResponseDTO> getById(@PathVariable Long id){
        return ResponseEntity.ok(service.getExpenseById(id));
    }
    //update
    @PutMapping("/{id}")
    public ResponseEntity<ExpenseResponseDTO> update(
            @PathVariable Long id,
           @Valid @RequestBody ExpenseRequestDTO dto
    ){
        return ResponseEntity.ok(service.updateExpense(id,dto));
    }

    //delete
    public ResponseEntity<Void> delete(@PathVariable Long id){
        service.deleteExpense(id);
        return ResponseEntity.noContent().build();
    }
}
