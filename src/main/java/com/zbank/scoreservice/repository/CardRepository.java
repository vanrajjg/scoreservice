package com.zbank.scoreservice.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.zbank.scoreservice.entity.Card;

public interface CardRepository extends JpaRepository<Card, UUID>{

    int countByPan(String pan);

}
