package com.travigo.repository;

import com.travigo.entity.Proposal;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProposalRepository extends JpaRepository<Proposal, Long> {
    List<Proposal> findByRequestId(Long requestId);
    List<Proposal> findByAgencyId(Long agencyId);
}
