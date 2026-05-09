package com.zbank.scoreservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.zbank.scoreservice.entity.CreditScore;

@Repository
public interface CreditScoreRepository extends JpaRepository<CreditScore, String>{

}
