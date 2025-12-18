package com.example.library.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class MemberResponse {
    private String id;
    private String name;
    private String email;
    private String phone;
    private LocalDate joinDate;
    private String status;
}
