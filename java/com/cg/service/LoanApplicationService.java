package com.cg.service;

import java.util.List;

import com.cg.dto.LoanApplicationDto;
import com.cg.entity.LoanApplication;

public interface LoanApplicationService {
	
	public LoanApplication createLoanBooking(LoanApplicationDto dto);
	
	public List<LoanApplication> getAllLoanBooking();
	
	public LoanApplication getBookingById(long id);
	
	public LoanApplication updateStatus(long id,String status);

}
