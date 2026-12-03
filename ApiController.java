package com.aliya.backend.controller;
import com.aliya.backend.model.*;
import com.aliya.backend.repository.*;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.*;
import java.util.stream.Collectors;
@RestController
@RequestMapping("/api")
public class ApiController {
  private final ProposalResponseRepository responses;
  private final MemoryRepository memories;
  private final LoveMessageRepository messages;
  public ApiController(ProposalResponseRepository r, MemoryRepository m, LoveMessageRepository l){responses=r;memories=m;messages=l;}
  @GetMapping({"","/"}) public Map<String,Object> home(){return Map.of("name","ALIYA Universe API","status","running");}
  @GetMapping("/health") public Map<String,Object> health(){return Map.of("status","ok","database","MongoDB");}
  @PostMapping("/proposal/respond") public ResponseEntity<?> respond(@RequestBody Map<String,Object> body){
    String answer=String.valueOf(body.getOrDefault("answer",body.getOrDefault("response","")));
    if(answer.isBlank()) return ResponseEntity.badRequest().body(Map.of("error","answer is required"));
    ProposalResponse item=new ProposalResponse();
    item.setName(String.valueOf(body.getOrDefault("name","Aliya")));
    item.setAnswer(answer); item.setMessage(String.valueOf(body.getOrDefault("message","")));
    return ResponseEntity.ok(responses.save(item));
  }
  @GetMapping("/memories") public List<Memory> getMemories(){return memories.findAll().stream().sorted(Comparator.comparing(Memory::getCreatedAt,Comparator.nullsLast(Comparator.reverseOrder()))).collect(Collectors.toList());}
  @GetMapping("/admin/dashboard") public Map<String,Object> dashboard(){
    long yes=responses.countByAnswerIgnoreCase("yes"), no=responses.countByAnswerIgnoreCase("no");
    return Map.of("total_responses",responses.count(),"yes_count",yes,"no_count",no,"memories_count",memories.count(),
      "responses",responses.findAll(),"messages",messages.findAll());
  }
  @PostMapping("/admin/memories") public Memory addMemory(@RequestBody Memory memory){memory.setId(null);return memories.save(memory);}
  @PutMapping("/admin/memories/{id}") public ResponseEntity<Memory> updateMemory(@PathVariable String id,@RequestBody Memory input){
    return memories.findById(id).map(m->{m.setTitle(input.getTitle());m.setDescription(input.getDescription());m.setImageUrl(input.getImageUrl());return ResponseEntity.ok(memories.save(m));}).orElse(ResponseEntity.notFound().build());
  }
  @DeleteMapping("/admin/memories/{id}") public ResponseEntity<?> deleteMemory(@PathVariable String id){
    if(!memories.existsById(id)) return ResponseEntity.notFound().build(); memories.deleteById(id);return ResponseEntity.noContent().build();
  }
  @PostMapping("/admin/messages") public LoveMessage addMessage(@RequestBody LoveMessage message){message.setId(null);return messages.save(message);}
}
