package com.travigo.controller;

import com.travigo.entity.Proposal;
import com.travigo.repository.ProposalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/proposals")
@CrossOrigin(origins = "*")
public class ProposalController {

    @Autowired
    private ProposalRepository proposalRepository;

    @PostMapping
    public ResponseEntity<?> createProposal(@RequestBody Proposal proposal) {
        return ResponseEntity.ok(proposalRepository.save(proposal));
    }

    @GetMapping("/request/{requestId}")
    public List<Proposal> getProposalsByRequest(@PathVariable Long requestId) {
        return proposalRepository.findByRequestId(requestId);
    }

    @GetMapping("/agency/{agencyId}")
    public List<Proposal> getProposalsByAgency(@PathVariable Long agencyId) {
        return proposalRepository.findByAgencyId(agencyId);
    }

    @PutMapping("/{id}/accept")
    public ResponseEntity<?> acceptProposal(@PathVariable Long id) {
        Proposal proposal = proposalRepository.findById(id).orElseThrow();
        proposal.setStatus("ACCEPTED");
        return ResponseEntity.ok(proposalRepository.save(proposal));
    }
}
