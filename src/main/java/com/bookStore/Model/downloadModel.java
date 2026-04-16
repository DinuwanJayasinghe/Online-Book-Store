package com.bookStore.Model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Transient;
import org.springframework.data.mongodb.core.mapping.Document;
import java.util.Date;

@Document(collection = "Downloads") // MongoDB collection name@Data
@AllArgsConstructor // Lombok annotations for constructors
@NoArgsConstructor // Lombok annotations for constructors
@Data // Lombok annotations for getters and setters
@Builder // lombok annotation to create a builder class for the class


public class downloadModel {

    @Id
    private long downloadId;
    @Transient
    private int bookId;
    @Transient
    private int customerId;
    private Date downloadDate;
    private String downloadStatus;

}
