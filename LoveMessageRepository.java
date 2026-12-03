package com.aliya.backend.repository;
import com.aliya.backend.model.LoveMessage;
import org.springframework.data.mongodb.repository.MongoRepository;
public interface LoveMessageRepository extends MongoRepository<LoveMessage,String> {}
