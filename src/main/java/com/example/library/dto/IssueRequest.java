package com.example.library.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.time.LocalDate;

@Data
public class IssueRequest {
    @NotBlank(message = "Book ID is required")
    private String bookId;
    
    @NotBlank(message = "Member ID is required")
    private String memberId;
    
    @NotNull(message = "Issue date is required")
    private LocalDate issueDate;
    
    private LocalDate dueDate;
    
    private String status;
}
