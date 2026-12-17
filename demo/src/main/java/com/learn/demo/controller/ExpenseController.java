package com.learn.demo.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.learn.demo.dto.CategorizedExpense;
import com.learn.demo.dto.ExpenseCategorizeRequest;
import com.learn.demo.service.ExpenseAiService;

@RestController
@RequestMapping("/api/expenses")
public class ExpenseController {
	
	private  ExpenseAiService  aiService;
	
	public ExpenseController(ExpenseAiService  aiService) {
		this.aiService=aiService;
 	}
    @PostMapping("/categorize")
    public ResponseEntity<List<CategorizedExpense>> categorize(
            @RequestBody ExpenseCategorizeRequest request) {
        try {
        	System.out.println(request);
            return ResponseEntity.ok(aiService.categorize(request.getExpenses()));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }
}