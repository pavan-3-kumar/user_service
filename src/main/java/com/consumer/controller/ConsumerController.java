package com.consumer.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.consumer.entity.ConsumerInfoDto;
import com.consumer.service.ConsumerService;

import lombok.extern.slf4j.Slf4j;

@RestController
@Slf4j
public class ConsumerController {

	@Autowired
	ConsumerService consumerService;
	
	@GetMapping("/user/v1/getUser/{userId}")
	public ResponseEntity<?> getUser(@PathVariable String userId){
		
			try {
				ConsumerInfoDto	user = consumerService.getUser(userId);
				return new ResponseEntity<>(user , HttpStatus.OK);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				log.info("user was not found.");
				return new ResponseEntity<>("user not Found",HttpStatus.NOT_FOUND);
			}
		
	}
	
	@PostMapping("/user/v1/createupdate")
	public ResponseEntity<?> createUpdate(@RequestBody ConsumerInfoDto consumerInfoDto){
		try {
			ConsumerInfoDto consumer = consumerService.createOrUpdateUser(consumerInfoDto);
			return new ResponseEntity<>(consumer,HttpStatus.OK);
		}catch(Exception e) {
			log.info("Error while creating/updating the consumer.");
			return new ResponseEntity<>(e.getMessage(),HttpStatus.BAD_GATEWAY);
		}
	}
}
