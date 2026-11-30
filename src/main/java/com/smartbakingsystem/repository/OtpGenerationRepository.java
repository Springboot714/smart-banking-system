package com.smartbakingsystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.smartbakingsystem.model.Customer;
import com.smartbakingsystem.model.EmailOtp;
import java.util.List;


@Repository
public interface OtpGenerationRepository extends JpaRepository<EmailOtp, Integer> {
	
	
	public EmailOtp findByCustomer(Customer customer);
	

}
