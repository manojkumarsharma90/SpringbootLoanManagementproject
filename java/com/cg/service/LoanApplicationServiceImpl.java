package com.cg.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cg.dto.LoanApplicationDto;
import com.cg.entity.LoanApplication;
import com.cg.exception.DuplicateLoanApplicationException;
import com.cg.exception.InvalidLoanAmountException;
import com.cg.exception.LoanNotFoundException;
import com.cg.repo.LoanApplicationRepo;

@Service
public class LoanApplicationServiceImpl implements LoanApplicationService {

	@Autowired
	LoanApplicationRepo repo;
	
	@Override
	public LoanApplication createLoanBooking(LoanApplicationDto dto) {
		if(dto.getLoanamt()<0 || dto.getLoanamt()>5000000) {
			throw new InvalidLoanAmountException("loan Amount should be between 0 and 5000000");
		}
		
		Optional<LoanApplication> optBook=repo.findByAppName(dto.getAppName());
		
		if(optBook.isPresent() && optBook.get().getStatus().equals("PENDING")) {
			throw new DuplicateLoanApplicationException(" user Already has a pending Loan booking");
		}
		
		LoanApplication saveLoanBook=new LoanApplication(dto.getAppName(),dto.getLoanamt(),"PENDING");
		
		repo.save(saveLoanBook);
		
		
		return saveLoanBook;
		
	}

	@Override
	public List<LoanApplication> getAllLoanBooking() {
		
		List<LoanApplication> lb=repo.findAll();
		return lb;
	}

	@Override
	public LoanApplication getBookingById(long id) {
		Optional<LoanApplication> lb=repo.findById(id);
		if(lb.isPresent()) {
			return lb.get();
		}
		else throw new LoanNotFoundException ("No booking found with id "+id);
	}

	@Override
	public LoanApplication updateStatus(long id, String status) {
		
	Optional<LoanApplication> cb=repo.findById(id);
		
		if(cb.isPresent()) {
			LoanApplication loanBook=cb.get();
			loanBook.setStatus(status);
			repo.save(loanBook);
			return loanBook;
		}
		
		else 
			throw new LoanNotFoundException("No Booking Found with id "+id);
		
		
	}
	}

