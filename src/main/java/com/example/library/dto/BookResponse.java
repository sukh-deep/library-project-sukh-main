package com.example.library.dto;

import lombok.Data;

@Data
public class BookResponse {
    private String id;
    private String title;
    private String author;
    private String isbn;
    private Integer quantity;
}
