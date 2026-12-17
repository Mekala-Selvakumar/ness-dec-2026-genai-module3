package com.learn.springaidemo2.model;

import lombok.Data;

@Data
public class FeedbackAnalysis {
    private String sentiment;
    private String issue;
    private String suggestion;

 }
