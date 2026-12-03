package com.aliya.backend.repository;
import com.aliya.backend.model.Memory;
import org.springframework.data.mongodb.repository.MongoRepository;
public interface MemoryRepository extends MongoRepository<Memory,String> {}
