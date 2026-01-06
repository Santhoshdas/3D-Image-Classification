package com.reconstruction.backend.repository;
import org.springframework.data.mongodb.repository.MongoRepository;

import com.reconstruction.backend.model.ImageModel;
public interface ImageRepository extends MongoRepository<ImageModel, String> {
    
}
