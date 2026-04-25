package com.travigo.controller;

import com.travigo.entity.TravelRequest;
import com.travigo.repository.TravelRequestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/requests")
@CrossOrigin(origins = "*")
public class RequestController {

    @Autowired
    private TravelRequestRepository requestRepository;

    @PostMapping
    public ResponseEntity<?> createRequest(@RequestBody TravelRequest request) {
        return ResponseEntity.ok(requestRepository.save(request));
    }

    @GetMapping
    public List<TravelRequest> getAllRequests() {
        return requestRepository.findAll();
    }

    @GetMapping("/user/{userId}")
    public List<TravelRequest> getRequestsByUser(@PathVariable Long userId) {
        return requestRepository.findByUserId(userId);
    }

    @GetMapping("/open")
    public List<TravelRequest> getOpenRequests() {
        return requestRepository.findByStatus("OPEN");
    }
}
