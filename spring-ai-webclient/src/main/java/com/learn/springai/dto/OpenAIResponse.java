package com.learn.springai.dto;

import java.util.List;

public record OpenAIResponse(List<Choice> choices) {}

