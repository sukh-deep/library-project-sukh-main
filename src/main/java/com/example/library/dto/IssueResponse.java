package com.example.library.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class IssueResponse {
    private String id;
    private String bookId;
    private String memberId;
    private LocalDate issueDate;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private String status;
}
