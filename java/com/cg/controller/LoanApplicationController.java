package com.cg.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.cg.dto.LoanApplicationDto;
import com.cg.dto.LoanApplicationStatusUpdateDto;
import com.cg.entity.LoanApplication;
import com.cg.service.LoanApplicationService;


@RestController
public class LoanApplicationController {
	
	
	@Autowired
	LoanApplicationService service;
	
	@PostMapping("/loans")
	public ResponseEntity<LoanApplication> addCabBooking(@RequestBody LoanApplicationDto dto){
		
		LoanApplication cb=service.createLoanBooking(dto);
		
		return new ResponseEntity<LoanApplication>(cb,HttpStatus.CREATED);
		
		}
	
	@GetMapping("/loans")
	public ResponseEntity<List<LoanApplication>> viewallBooking(){
		List<LoanApplication> lstBooking=service.getAllLoanBooking();
		
		return new ResponseEntity<List<LoanApplication>>(lstBooking,HttpStatus.OK);
	}
	
	@GetMapping("/loans/{id}")
	public ResponseEntity<LoanApplication> viewCbokingbyId(@PathVariable("id") long id){
		
		LoanApplication cb=service.getBookingById(id);
		
		return new ResponseEntity<LoanApplication>(cb,HttpStatus.OK);
		
	}
	
	@PutMapping("/loans/{id}/status")
	public ResponseEntity<LoanApplication> updateBookingStatus(@PathVariable("id") long id,@RequestBody LoanApplicationStatusUpdateDto dto){
		LoanApplication updateBooking=service.updateStatus(id, dto.getStatus());
		return new ResponseEntity<LoanApplication>(updateBooking,HttpStatus.OK);
		
		
		
	}

}
