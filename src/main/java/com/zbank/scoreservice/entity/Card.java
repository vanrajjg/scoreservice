package com.zbank.scoreservice.entity;

import java.time.LocalDate;
import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "card")
public class Card {

	@Id
    @GeneratedValue
    private UUID uuid;

    private String pan;

    @Enumerated(EnumType.STRING)
    private CardType cardType;

    @Enumerated(EnumType.STRING)
    private CardLimit cardLimit;

    private LocalDate issueDate;
    private LocalDate expiryDate;

    private String cvvHash;
    private String pinHash;

    private Boolean firstTimeLogin;
    private Boolean isActive;
	
    public UUID getUuid() {
		return uuid;
	}
	
	public void setUuid(UUID uuid) {
		this.uuid = uuid;
	}
	
	public String getPan() {
		return pan;
	}
	
	public void setPan(String pan) {
		this.pan = pan;
	}
	
	public CardType getCardType() {
		return cardType;
	}
	
	public void setCardType(CardType cardType) {
		this.cardType = cardType;
	}
	
	public CardLimit getCardLimit() {
		return cardLimit;
	}
	
	public void setCardLimit(CardLimit cardLimit) {
		this.cardLimit = cardLimit;
	}
	
	public LocalDate getIssueDate() {
		return issueDate;
	}
	
	public void setIssueDate(LocalDate issueDate) {
		this.issueDate = issueDate;
	}
	
	public LocalDate getExpiryDate() {
		return expiryDate;
	}
	
	public void setExpiryDate(LocalDate expiryDate) {
		this.expiryDate = expiryDate;
	}
	
	public String getCvvHash() {
		return cvvHash;
	}
	
	public void setCvvHash(String cvvHash) {
		this.cvvHash = cvvHash;
	}
	
	public String getPinHash() {
		return pinHash;
	}
	
	public void setPinHash(String pinHash) {
		this.pinHash = pinHash;
	}
	
	public Boolean getFirstTimeLogin() {
		return firstTimeLogin;
	}
	
	public void setFirstTimeLogin(Boolean firstTimeLogin) {
		this.firstTimeLogin = firstTimeLogin;
	}
	
	public Boolean getIsActive() {
		return isActive;
	}
	
	public void setIsActive(Boolean isActive) {
		this.isActive = isActive;
	}
}
