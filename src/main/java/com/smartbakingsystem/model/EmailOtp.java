package com.smartbakingsystem.model;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class EmailOtp {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer otpId;
	
	private String OtpHash;
	
	private LocalDateTime expiryTime;
	
	private boolean isVerified;
	
	@CreationTimestamp
	private LocalDateTime createdAt;
	
	private LocalDateTime verifiedAt;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "customer_id", nullable = false)
	private Customer customer;
	
	

}
