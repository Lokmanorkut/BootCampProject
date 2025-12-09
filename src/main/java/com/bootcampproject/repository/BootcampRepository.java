package com.bootcampproject.repository;

import com.bootcampproject.entity.Bootcamp;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BootcampRepository extends JpaRepository<Bootcamp, Long> {
    boolean existsByName(String name);
}