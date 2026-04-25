package com.travigo.controller;

import com.travigo.entity.Message;
import com.travigo.repository.MessageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/messages")
@CrossOrigin(origins = "*")
public class MessageController {

    @Autowired
    private MessageRepository messageRepository;

    @PostMapping
    public ResponseEntity<?> sendMessage(@RequestBody Message message) {
        return ResponseEntity.ok(messageRepository.save(message));
    }

    @GetMapping("/{userId}/{agencyId}")
    public List<Message> getChatHistory(@PathVariable Long userId, @PathVariable Long agencyId) {
        return messageRepository.findByUserIdAndAgencyIdOrderByTimestampAsc(userId, agencyId);
    }
}
