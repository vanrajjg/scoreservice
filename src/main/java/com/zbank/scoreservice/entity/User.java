package com.zbank.scoreservice.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "users")
public class User {

	 @Id
    @Column(name = "pan", length = 10)
    private String pan;

    @Column(name = "first_name", nullable = false, length = 100)
    private String firstName;

    @Column(name = "last_name", nullable = false, length = 100)
    private String lastName;

    @Column(name = "email", nullable = false, unique = true, length = 255)
    private String email;

    @Column(name = "mobile", nullable = false, unique = true, length = 15)
    private String mobile;

    @Column(name = "city", length = 100)
    private String city;

    @Column(name = "aadhaar", unique = true, length = 12)
    private String aadhaar;

    @Column(name = "voter_id", unique = true, length = 20)
    private String voterId;

    @Column(name = "credit_score")
    private Integer creditScore = 0;

    @Column(name = "number_of_cards")
    private Integer numberOfCards = 0;
	
    public String getPan() {
		return pan;
	}
	
	public void setPan(String pan) {
		this.pan = pan;
	}
	
	public String getFirstName() {
		return firstName;
	}
	
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}
	
	public String getLastName() {
		return lastName;
	}
	
	public void setLastName(String lastName) {
		this.lastName = lastName;
	}
	
	public String getEmail() {
		return email;
	}
	
	public void setEmail(String email) {
		this.email = email;
	}
	
	public String getMobile() {
		return mobile;
	}
	
	public void setMobile(String mobile) {
		this.mobile = mobile;
	}
	
	public String getCity() {
		return city;
	}
	
	public void setCity(String city) {
		this.city = city;
	}
	
	public String getAadhaar() {
		return aadhaar;
	}
	
	public void setAadhaar(String aadhaar) {
		this.aadhaar = aadhaar;
	}
	
	public String getVoterId() {
		return voterId;
	}
	
	public void setVoterId(String voterId) {
		this.voterId = voterId;
	}
	
	public Integer getCreditScore() {
		return creditScore;
	}
	
	public void setCreditScore(Integer creditScore) {
		this.creditScore = creditScore;
	}
	
	public Integer getNumberOfCards() {
		return numberOfCards;
	}
	
	public void setNumberOfCards(Integer numberOfCards) {
		this.numberOfCards = numberOfCards;
	}
}
