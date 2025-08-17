package com.example.demo1.service;

import org.springframework.kafka.annotation.KafkaListener;

import com.example.demo1.model.Patient;

public class KafkaServicePatients {
	@KafkaListener(topics = "new-patients-added", groupId = "admin-patient-group")
	public void listen(Patient patient) {
	    System.out.println("Received Patient: " + patient);
	}


}
