package com.bookStore.Model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Transient;
import org.springframework.data.mongodb.core.mapping.Document;
import java.util.Date;

@Document(collection = "Books") // MongoDB collection name@Data
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder // lombok annotation to create a builder class for the class


public class bookModel {

    @Transient // This field is not stored in the database
    public static final String SEQUENCE_NAME = "book_sequence";

    @Id
    private long bookID;
    private String bookName;
    private String authorName;
    private String price;
    private String publisher;
    private Date publishDate;
    private String category;
    private String status; // available or not available




}
