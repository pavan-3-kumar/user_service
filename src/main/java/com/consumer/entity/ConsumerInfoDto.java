package com.consumer.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
@JsonIgnoreProperties(ignoreUnknown = true)
@Builder
public class ConsumerInfoDto {
	
	@Id
	private String userId;
	
	private String firstName;
	
	private String lastName;
	
	private Long phoneNumber;
	
	private String email;
	
	private String profilePic;
	
	public ConsumerInfo transformToConsumerInfo() {
          return ConsumerInfo.builder()
        		  			.userId(userId)
        		  			.firstName(firstName)
        		  			.lastName(lastName)
        		  			.phoneNumber(phoneNumber)
        		  			.profilePic(profilePic)
        		  			.email(email)
        		  			.build();
	}
}
