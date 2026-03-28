package com.cg.dto;

public class LoanApplicationDto {
	
	private String appName;
	
	private Double loanamt;
	
	private String status;

	public LoanApplicationDto() {
		super();
	}

	public LoanApplicationDto(String appName, Double loanamt) {
		super();
		this.appName = appName;
		this.loanamt = loanamt;
	}

	public String getAppName() {
		return appName;
	}

	public void setAppName(String appName) {
		this.appName = appName;
	}

	public Double getLoanamt() {
		return loanamt;
	}

	public void setLoanamt(Double loanamt) {
		this.loanamt = loanamt;
	}
	
	

}
