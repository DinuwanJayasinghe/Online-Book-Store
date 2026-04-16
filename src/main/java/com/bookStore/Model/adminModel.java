package com.bookStore.Model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Date;

@Document(collection = "Admin") // MongoDB collection name@Data
@AllArgsConstructor // Lombok annotations for constructors
@NoArgsConstructor // Lombok annotations for constructors
@Data // Lombok annotations for getters and setters
@Builder // lombok annotation to create a builder class for the class

public class adminModel {

    //It include the entity fields for transfer objects (DTOs) for admin entity

    @Id // primary key
    private long adminId;
    private String adminName;
    private String email;
    private String password;
    private String confirmPassword;
    private Date createdDate;
    private byte[] profile;
}
