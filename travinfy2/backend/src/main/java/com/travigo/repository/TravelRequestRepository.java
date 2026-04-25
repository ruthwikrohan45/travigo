package com.travigo.repository;

import com.travigo.entity.TravelRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TravelRequestRepository extends JpaRepository<TravelRequest, Long> {
    List<TravelRequest> findByUserId(Long userId);
    List<TravelRequest> findByStatus(String status);
}
