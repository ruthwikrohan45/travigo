package com.travigo.controller;

import com.travigo.entity.Agency;
import com.travigo.entity.User;
import com.travigo.repository.AgencyRepository;
import com.travigo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private AgencyRepository agencyRepository;

    @PostMapping("/user/signup")
    public ResponseEntity<?> userSignup(@RequestBody User user) {
        if (userRepository.findByEmail(user.getEmail()).isPresent()) {
            return ResponseEntity.badRequest().body("Email already exists");
        }
        return ResponseEntity.ok(userRepository.save(user));
    }

    @PostMapping("/user/login")
    public ResponseEntity<?> userLogin(@RequestBody User user) {
        Optional<User> foundUser = userRepository.findByEmail(user.getEmail());
        if (foundUser.isPresent() && foundUser.get().getPassword().equals(user.getPassword())) {
            return ResponseEntity.ok(foundUser.get());
        }
        return ResponseEntity.status(401).body("Invalid credentials");
    }

    @PostMapping("/agency/signup")
    public ResponseEntity<?> agencySignup(@RequestBody Agency agency) {
        if (agencyRepository.findByEmail(agency.getEmail()).isPresent()) {
            return ResponseEntity.badRequest().body("Email already exists");
        }
        return ResponseEntity.ok(agencyRepository.save(agency));
    }

    @PostMapping("/agency/login")
    public ResponseEntity<?> agencyLogin(@RequestBody Agency agency) {
        Optional<Agency> foundAgency = agencyRepository.findByEmail(agency.getEmail());
        if (foundAgency.isPresent() && foundAgency.get().getPassword().equals(agency.getPassword())) {
            return ResponseEntity.ok(foundAgency.get());
        }
        return ResponseEntity.status(401).body("Invalid credentials");
    }
}
