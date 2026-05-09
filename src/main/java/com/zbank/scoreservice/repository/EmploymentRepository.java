package com.zbank.scoreservice.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.zbank.scoreservice.entity.Employment;

@Repository
public interface EmploymentRepository extends JpaRepository<Employment, Long>{

    Optional<Employment> findTopByPan(String pan);
}
