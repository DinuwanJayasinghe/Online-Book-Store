package com.bookStore.Model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Transient;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "Users")
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class userModel {

    @Transient
    public static final String SEQUENCE_NAME = "users_sequence";

    @Id
    private long userId;
    private String userName;
    private String email;
    private String password;
    private String confirmPassword;
    private String profile; // This will store Base64 string or image URL
}