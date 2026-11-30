package com.smartbakingsystem.service;

import org.springframework.stereotype.Service;

import com.smartbakingsystem.dto.response.ApiResponseDTO;

@Service
public interface OtpManagementService {
	
	
	public ApiResponseDTO<?> OtpVerification(String Otp, Integer otpId);
	
	
	
	

}
