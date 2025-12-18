package com.example.library.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDate;

@Data
@Document(collection = "members")
public class Member {
    @Id
    private String id;
    private String name;
    private String email;
    private String phone;
    private LocalDate joinDate;
    private String status;
}
