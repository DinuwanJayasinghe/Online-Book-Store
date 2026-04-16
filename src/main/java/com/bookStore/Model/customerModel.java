package com.bookStore.Model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Transient;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

@Data // Lombok annotations for getters and setters
@NoArgsConstructor // Lombok annotations for constructors
@AllArgsConstructor // Lombok annotations for constructors
@Document(collection = "Customers") // MongoDB collection name
@Builder // Lombok annotations for builder pattern

public class customerModel {

    @Transient // This field is not stored in the database
    public static final String SEQUENCE_NAME = "customers_sequence";

    @Id // Primary key of the docum ent
    private long customerId;
    private String customerName;
    private String bookCount;
    private String bookID;

    @Indexed(unique = true) // Unique index on email field
    private String email;
    private String status;
    private String profile; // will be copied from user.profile
    private String userId;  // userId to fetch profile image
}