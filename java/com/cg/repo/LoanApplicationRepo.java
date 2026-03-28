package com.cg.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cg.entity.LoanApplication;

@Repository
public interface LoanApplicationRepo extends JpaRepository<LoanApplication, Long> {
	
	public Optional<LoanApplication> findByAppName(String appName);

}
