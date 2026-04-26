package com.example.Sarcastic.poet.Dto;

public record PoemResponse(
        String title,
        String poem_text,
        String rhyme_scheme
) {
}
