package com.zbank.scoreservice.entity;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "employment")
public class Employment {
	

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "pan", nullable = false, length = 10)
    private String pan;

    @Column(name = "employer", nullable = false)
    private String employer;

    @Column(name = "exp", precision = 4, scale = 1)
    private BigDecimal exp;

    @Column(name = "total_exp", precision = 4, scale = 1)
    private BigDecimal totalExp;

    @Column(name = "monthly_salary", precision = 12, scale = 2)
    private BigDecimal monthlySalary;
    
    public Employment() {}
    
	public Employment(Long id, String pan, String employer, BigDecimal exp, BigDecimal totalExp,
			BigDecimal monthlySalary) {
		super();
		this.id = id;
		this.pan = pan;
		this.employer = employer;
		this.exp = exp;
		this.totalExp = totalExp;
		this.monthlySalary = monthlySalary;
	}



	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getPan() {
		return pan;
	}

	public void setPan(String pan) {
		this.pan = pan;
	}

	public String getEmployer() {
		return employer;
	}

	public void setEmployer(String employer) {
		this.employer = employer;
	}

	public BigDecimal getExp() {
		return exp;
	}

	public void setExp(BigDecimal exp) {
		this.exp = exp;
	}

	public BigDecimal getTotalExp() {
		return totalExp;
	}

	public void setTotalExp(BigDecimal totalExp) {
		this.totalExp = totalExp;
	}

	public BigDecimal getMonthlySalary() {
		return monthlySalary;
	}

	public void setMonthlySalary(BigDecimal monthlySalary) {
		this.monthlySalary = monthlySalary;
	}
}
