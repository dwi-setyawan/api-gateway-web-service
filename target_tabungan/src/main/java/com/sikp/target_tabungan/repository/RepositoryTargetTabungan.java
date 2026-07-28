package com.sikp.target_tabungan.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.sikp.target_tabungan.model.ModelTargetTabungan;

public interface RepositoryTargetTabungan 
extends MongoRepository<ModelTargetTabungan, String> {
    
}
