package com.zbank.scoreservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.zbank.scoreservice.entity.User;

@Repository
public interface UserRepository extends JpaRepository<User, String>{

}
