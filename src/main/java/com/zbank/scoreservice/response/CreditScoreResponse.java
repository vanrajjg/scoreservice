package com.zbank.scoreservice.response;

public class CreditScoreResponse {

	private String pan;
    private int creditScore;
    private String status;
    
    public CreditScoreResponse(String pan, int creditScore, String status) {
        this.pan = pan;
        this.creditScore = creditScore;
        this.status = status;
    }

	public String getPan() {
		return pan;
	}

	public void setPan(String pan) {
		this.pan = pan;
	}

	public int getCreditScore() {
		return creditScore;
	}

	public void setCreditScore(int creditScore) {
		this.creditScore = creditScore;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}
}
