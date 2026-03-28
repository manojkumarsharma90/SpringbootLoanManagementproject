package com.cg.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="loan_application")
public class LoanApplication {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long loanId;
	
	private String appName;
	
	private Double loanAmt;
	
	private String status;

	public LoanApplication() {
		super();
	}

	public LoanApplication(Long loanId, String appName, Double loanAmt, String status) {
		super();
		this.loanId = loanId;
		this.appName = appName;
		this.loanAmt = loanAmt;
		this.status = status;
	}
	
	

	public LoanApplication(String appName, Double loanAmt, String status) {
		super();
		this.appName = appName;
		this.loanAmt = loanAmt;
		this.status = status;
	}

	public Long getLoanId() {
		return loanId;
	}

	public void setLoanId(Long loanId) {
		this.loanId = loanId;
	}

	public String getAppName() {
		return appName;
	}

	public void setAppName(String appName) {
		this.appName = appName;
	}

	public Double getLoanAmt() {
		return loanAmt;
	}

	public void setLoanAmt(Double loanAmt) {
		this.loanAmt = loanAmt;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	@Override
	public String toString() {
		return "LoanApplication [loanId=" + loanId + ", appName=" + appName + ", loanAmt=" + loanAmt + ", status="
				+ status + "]";
	}
	
	
	
}
	
	


