package com.consumer.service;

import java.util.Optional;
import java.util.function.Function;
import java.util.function.Supplier;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.consumer.entity.ConsumerInfo;
import com.consumer.entity.ConsumerInfoDto;
import com.consumer.repo.ConsumerRepository;

@Service
public class ConsumerService {

	@Autowired
	ConsumerRepository consumerRepo;
	
	public ConsumerInfoDto createOrUpdateUser(ConsumerInfoDto consumerInfoDto) {
		
		Function<ConsumerInfo,ConsumerInfo> update = user-> {
			user.setEmail(consumerInfoDto.getEmail());
			user.setFirstName(consumerInfoDto.getFirstName());
			user.setLastName(consumerInfoDto.getLastName());
			user.setPhoneNumber(consumerInfoDto.getPhoneNumber());
			user.setProfilePic(consumerInfoDto.getProfilePic());
			user.setUserId(consumerInfoDto.getUserId());
			// why we are passsing the same object that we received from database is we don't want to create a new object , just need to update the existing one
			return consumerRepo.save(user);
		};
		
	Supplier<ConsumerInfo> createUser = ()->{
			return consumerRepo.save(consumerInfoDto.transformToConsumerInfo());
	};
		// finding the user if we find the user we are updating the user with new details(map) , if we didn't find means just create the new user.
		ConsumerInfo consumerInfo = consumerRepo.findByUserId(consumerInfoDto.getUserId())
												.map(update)
												.orElseGet(createUser);
		// why we are passing the dto means , nondto/entity class is only to interact with the database , dto's are the ones which are used to work between internal
		// work
		return new ConsumerInfoDto(consumerInfo.getUserId(),
				consumerInfo.getFirstName(),
				consumerInfo.getLastName(),
				consumerInfo.getPhoneNumber(),
				consumerInfo.getEmail(),
				consumerInfo.getProfilePic());
	}

	public  ConsumerInfoDto getUser(String userId) throws Exception {
		Optional<ConsumerInfo> consumerOpt = consumerRepo.findByUserId(userId);
		if(consumerOpt.isEmpty()) {
			throw new Exception("user not found.");
		}
		ConsumerInfo consumerInfo = consumerOpt.get();
		return new ConsumerInfoDto(consumerInfo.getUserId(),
				consumerInfo.getFirstName(),
				consumerInfo.getLastName(),
				consumerInfo.getPhoneNumber(),
				consumerInfo.getEmail(),
				consumerInfo.getProfilePic());
	}
	
}
