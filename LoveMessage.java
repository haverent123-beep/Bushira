package com.aliya.backend.model;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.Instant;
@Document("love_messages")
public class LoveMessage {
  @Id private String id;
  private String title;
  private String message;
  private Instant createdAt=Instant.now();
  public String getId(){return id;} public void setId(String v){id=v;}
  public String getTitle(){return title;} public void setTitle(String v){title=v;}
  public String getMessage(){return message;} public void setMessage(String v){message=v;}
  public Instant getCreatedAt(){return createdAt;} public void setCreatedAt(Instant v){createdAt=v;}
}
