package com.example.library.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class BookRequest {
    @NotBlank(message = "Title is required")
    private String title;
    
    private String author;
    
    private String isbn;
    
    @NotNull(message = "Quantity is required")
    private Integer quantity;
}
