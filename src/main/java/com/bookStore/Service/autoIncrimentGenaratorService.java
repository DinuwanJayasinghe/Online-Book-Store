package com.bookStore.Service;

import com.bookStore.Model.idModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoOperations;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Objects;
import static org.springframework.data.mongodb.core.FindAndModifyOptions.options;
import static org.springframework.data.mongodb.core.query.Criteria.where;
import static org.springframework.data.mongodb.core.query.Query.query;

@Transactional
@Service
public class autoIncrimentGenaratorService {

    @Autowired
    private MongoOperations mongoOperations; // MongoOperations is an interface that provides methods for performing operations on a MongoDB database. It is part of the Spring Data MongoDB framework and is used to interact with MongoDB collections and documents in a more convenient way than using the raw MongoDB Java driver. It provides methods for CRUD (Create, Read, Update, Delete) operations, as well as for querying and aggregating data in MongoDB.

    public long getNextSequence(String seqName) {
        // Find the sequence document by its ID
        idModel counter = mongoOperations.findAndModify(
                query(where("id").is(seqName)),
                new Update().inc("seq", 1),
                options().returnNew(true).upsert(true),
                idModel.class);
        return !Objects.isNull(counter) ? counter.getSeq() : 1;
    }
}
