package com.learn.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data @AllArgsConstructor
public class CategorizedExpense {
    private String expense;
    private String category;
    private String confidence;  // HIGH / MEDIUM / LOW
}
