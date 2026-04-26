package com.example.Sarcastic.poet.Dto;

public record AiResponse(
        String message,
        PoemResponse poem
) {}
