package com.zbank.scoreservice.service;

import java.math.BigDecimal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.zbank.scoreservice.entity.Employment;
import com.zbank.scoreservice.entity.User;
import com.zbank.scoreservice.repository.CardRepository;
import com.zbank.scoreservice.repository.EmploymentRepository;
import com.zbank.scoreservice.repository.UserRepository;
import com.zbank.scoreservice.response.CreditScoreResponse;

@Service
public class CreditScoreService {

	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private CardRepository cardRepository;
	
	@Autowired
	private EmploymentRepository employmentRepository;
	
	public CreditScoreResponse getCreditScore(String pan) {

	    User user = userRepository.findById(pan)
	            .orElseThrow(() -> new RuntimeException("User not found"));

	    // 1. return existing score
	    if (user.getCreditScore() != null && user.getCreditScore() > 0) {
	        return new CreditScoreResponse(pan, user.getCreditScore(), "EXISTING");
	    }

	    Employment emp = employmentRepository.findTopByPan(pan)
	            .orElseThrow(() -> new RuntimeException("Employment not found"));

	    BigDecimal monthlySalary = emp.getMonthlySalary();
	    BigDecimal annualSalary = monthlySalary.multiply(BigDecimal.valueOf(12));

	    int cardCount = cardRepository.countByPan(pan);

	    int score;

	    // 2. Salary-based scoring FIRST
	    if (annualSalary.compareTo(BigDecimal.valueOf(200000)) > 0) {
	        score = 500;
	    }
	    else if (annualSalary.compareTo(BigDecimal.valueOf(50000)) > 0) {
	        score = 150;
	    }
	    else {
	        score = 50;
	    }

	    // 3. Card rule override (ONLY if strong condition met)
	    if (cardCount >= 2) {
	        score = 300;
	    }

	    // 4. Save
	    user.setCreditScore(score);
	    userRepository.save(user);

	    return new CreditScoreResponse(pan, score, "CALCULATED");
	}
}
