package com.bootcampproject.repository;

import com.bootcampproject.entity.Blacklist;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface BlacklistRepository extends JpaRepository<Blacklist, Long> {
    boolean existsByApplicantId(Long applicantId);
    Optional<Blacklist> findByApplicantId(Long applicantId);
}