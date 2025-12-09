package com.bootcampproject.repository;

import com.bootcampproject.entity.Application;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ApplicationRepository extends JpaRepository<Application, Long> {
    boolean existsByApplicantIdAndBootcampId(Long applicantId, Long bootcampId);
    List<Application> findByApplicantId(Long applicantId);
    List<Application> findByBootcampId(Long bootcampId);
}