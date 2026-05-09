package com.zbank.scoreservice.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.zbank.scoreservice.response.CreditScoreResponse;
import com.zbank.scoreservice.service.CreditScoreService;

@RestController
@RequestMapping("/credit-score")
public class CreditScoreController {

	@Autowired
	private CreditScoreService creditScoreService;
	
	@GetMapping("/{pan}")
    public ResponseEntity<CreditScoreResponse> getScore(@PathVariable String pan) {
        return ResponseEntity.ok(creditScoreService.getCreditScore(pan));
    }
}
