package com.smartbakingsystem.utils;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;

public class EmailSender {
	
	@Autowired
	JavaMailSender javaMailSender;
	
	public  void SignUpMail(String email, String otp, String firstname, String Lastname) {
		
		String name=firstname+" "+Lastname;
	    
		String html = """
				<html>
				<body>

				<h2>📚 Smart Banking system</h2>

				<p>Hello %s,</p>

				<p>Your OTP for email verification is:</p>

				<h1 style="color:blue;">%s</h1>

				<p>This OTP is valid for 5 minutes.</p>

				<p>Please do not share this OTP with anyone.</p>

				<br>

				<p>Thank You,</p>
				<p>Library Management Team</p>

				</body>
				</html>
				""".formatted(name,otp);
		
		MimeMessage message = javaMailSender.createMimeMessage();
		
		MimeMessageHelper helper= new MimeMessageHelper(message);
		
		try {
			helper.setFrom("smarkbankingsystem@gmail.com");
			helper.setTo(email);
			helper.setSubject("Login Sucessfully");
			helper.setText(html,true);
			javaMailSender.send(message);
		} catch (MessagingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}

}
