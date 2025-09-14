package com.cjc.app.service;

import javax.mail.internet.MimeMessage;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Component;

@Component
public class EmailService {

	@Autowired
	private JavaMailSender mailsender;

	@Value("${spring.mail.username}")
	private String from;

	public void sendMail(String to, String name, String password) {

		// logic to send mail

		SimpleMailMessage mail = new SimpleMailMessage();
		mail.setFrom(from);
		mail.setTo(to);
		mail.setSubject("Contact Info");
		mail.setText("Hii  ," + name + " \n \t  Your Registration Successfull... "
				+ "\n \t Your Temporary Password is : " + password);

		mailsender.send(mail);
	}

//	public void forgotPasswordMail(String to, String subject, String body) {
//		SimpleMailMessage mail = new SimpleMailMessage();
//		mail.setFrom(from);
//		mail.setTo(to);
//		mail.setSubject("Forgot Password Known");
//		mail.setText("Hii,  " + name + " \n  \t Your UserName is : " + to + "\n and Password is : " + password);
//
//		mailsender.send(mail);
//	}
	
	public boolean forgotPasswordMail(String to, String subject, String body) {
		
		boolean isSent=false;
		
		try {
		MimeMessage mimeMessege=mailsender.createMimeMessage();
		
		MimeMessageHelper messegeHelper=new MimeMessageHelper(mimeMessege);
		
		//messegeHelper.setFrom(from);
		messegeHelper.setTo(to);
		messegeHelper.setSubject(subject);
		messegeHelper.setText(body, true);

		mailsender.send(mimeMessege);
		
		isSent=true;
		
		}
		catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return isSent;
	}

}
