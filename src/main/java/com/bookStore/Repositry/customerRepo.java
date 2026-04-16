package com.bookStore.Repositry;

import com.bookStore.Model.customerModel;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface customerRepo extends MongoRepository<customerModel, String> {
    Optional<customerModel> findByEmail(String email);

    Optional<customerModel> findByBookID(String bookID );
    //MongoDB eke data save karana method eka
    //MongoRepository ekata pass karanna ona entity class eka and entity class eke id type eka
    //Model class eka hadapu database table (Collection) eke data transfer karanne
}
