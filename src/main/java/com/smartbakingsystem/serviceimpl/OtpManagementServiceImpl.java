package com.smartbakingsystem.serviceimpl;

import org.springframework.beans.factory.annotation.Autowired;
import com.smartbakingsystem.dto.response.ApiResponseDTO;
import com.smartbakingsystem.exception.CustomerIdNotFoundException;
import com.smartbakingsystem.model.EmailOtp;
import com.smartbakingsystem.repository.CustomerRepository;
import com.smartbakingsystem.repository.OtpGenerationRepository;
import com.smartbakingsystem.security.OtpHashUtil;
import com.smartbakingsystem.service.OtpManagementService;

public class OtpManagementServiceImpl implements OtpManagementService {
	
	
	@Autowired
	OtpGenerationRepository generationRepository;

	
	@Autowired
    CustomerRepository customerRepository;

	@Override
	public ApiResponseDTO<?> OtpVerification(String Otp, Integer otpId ) {
    	
    	
    	OtpHashUtil hashUtil= new OtpHashUtil();
    	
    	String hashOtp = hashUtil.hashOtp(Otp);
    	
    	
    	EmailOtp otpDetails = generationRepository.findById(otpId).orElseThrow(() -> new CustomerIdNotFoundException("Otp Id is not found"));
    	
    	
       String otpHash = otpDetails.getOtpHash();
       
       if()
    	
    	
    	
    	
    	
		
		return null;
	}}
