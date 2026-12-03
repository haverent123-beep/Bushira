package com.aliya.backend.model;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.Instant;
@Document("proposal_responses")
public class ProposalResponse {
  @Id private String id;
  private String name;
  private String answer;
  private String message;
  private Instant createdAt=Instant.now();
  public String getId(){return id;} public void setId(String v){id=v;}
  public String getName(){return name;} public void setName(String v){name=v;}
  public String getAnswer(){return answer;} public void setAnswer(String v){answer=v;}
  public String getMessage(){return message;} public void setMessage(String v){message=v;}
  public Instant getCreatedAt(){return createdAt;} public void setCreatedAt(Instant v){createdAt=v;}
}
