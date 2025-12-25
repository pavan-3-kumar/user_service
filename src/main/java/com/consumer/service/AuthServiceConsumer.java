package com.consumer.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.consumer.entity.ConsumerInfoDto;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthServiceConsumer {

	@Autowired
	ConsumerService consumerService;
	
	@Transactional
	@KafkaListener(topics = "${custom.kafka.topic.user-created}" ,groupId="${spring.kafka.consumer.group-id}")
	public void listen(ConsumerInfoDto consumerData) {
		try {
//			Object eventData
			log.info("successfully got kafka event."+consumerData);
			consumerService.createOrUpdateUser(consumerData);
			}catch(Exception e) {
			  e.printStackTrace();
		   }
	}
}
