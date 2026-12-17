package com.example.postgre.dto;

public record ResponseBoardDto(
        Long bno,
        String title,
        String content,
        String writer
) {
}
