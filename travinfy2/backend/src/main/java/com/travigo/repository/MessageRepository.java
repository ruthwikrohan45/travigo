package com.travigo.repository;

import com.travigo.entity.Message;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MessageRepository extends JpaRepository<Message, Long> {
    List<Message> findByUserIdAndAgencyIdOrderByTimestampAsc(Long userId, Long agencyId);
}
