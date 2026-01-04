package com.notificationservice_proj.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.notificationservice_proj.appconstants.AppConstants;
import com.notificationservice_proj.payload.EmailRequest;

@Service
public class EmailRequestListner {
	
	@Autowired
	private JavaMailSender javaMailSender;
	
	@KafkaListener(topics = AppConstants.TOPIC, groupId="group_email")
	public void kafakSubscriberContent(String emailRequest) {
		System.out.print("_____________ Msg fecthed From Kafka_________________");
		//the data which is coming as string from producer to consumer, will fetch here based , want emailid and message and put into the emailrequest
	ObjectMapper mapper =new ObjectMapper();
	try {
		EmailRequest emailContent = mapper.readValue(emailRequest, EmailRequest.class);//will copy the content into EmailRequest
	SimpleMailMessage sm=new SimpleMailMessage();
	sm.setTo(emailContent.getTo());
	sm.setSubject(emailContent.getSubject());
	sm.setText(emailContent.getBody());
	
	javaMailSender.send(sm);
	
	} catch (JsonProcessingException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
		
	}
	
	
	

}
