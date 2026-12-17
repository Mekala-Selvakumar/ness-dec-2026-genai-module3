package com.learn.demo.dto;

import java.util.List;

import lombok.Data;

@Data
public class ExpenseCategorizeRequest {
    private List<String> expenses;
}
