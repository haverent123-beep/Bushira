package com.aliya.backend.repository;
import com.aliya.backend.model.ProposalResponse;
import org.springframework.data.mongodb.repository.MongoRepository;
public interface ProposalResponseRepository extends MongoRepository<ProposalResponse,String> {
  long countByAnswerIgnoreCase(String answer);
}
