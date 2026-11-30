package com.smartbakingsystem.exception;

public class OtpMissmatchExpectionImpl {
	
	
	
	public static void OtpMissmatchExpectionImpl(String actualOtp, String expectedOtp) throws OtpMissmatchExpection{
		
		if(actualOtp.equals(expectedOtp)) {
			throw new OtpMissmatchExpection("Otp is Not Matched");
		}
		
	}

}
