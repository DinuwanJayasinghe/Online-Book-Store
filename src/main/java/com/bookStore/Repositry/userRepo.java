package com.bookStore.Repositry;

import com.bookStore.Model.userModel;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface userRepo extends MongoRepository<userModel, Long> {
    Optional<userModel> findByEmail(String email);

}
