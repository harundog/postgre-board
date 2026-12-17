package com.example.postgre.dto;

public record RequestBoardDto(
        String title,
        String content,
        String writer
) {
}
