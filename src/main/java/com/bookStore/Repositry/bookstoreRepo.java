package com.bookStore.Repositry;

import com.bookStore.Model.bookModel;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface bookstoreRepo extends MongoRepository<bookModel, String>  {

}
    //MongoDB eke data save karana method eka
    //MongoRepository ekata pass karanna ona entity class eka and entity class eke id type eka
    //Model class eka hadapu database table (Collection) eke data transfer karanne}
