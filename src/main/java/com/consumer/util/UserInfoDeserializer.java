package com.consumer.util;

import java.util.Map;

import org.apache.kafka.common.serialization.Deserializer;

import com.consumer.entity.ConsumerInfoDto;
import com.fasterxml.jackson.databind.ObjectMapper;

public class UserInfoDeserializer implements Deserializer<ConsumerInfoDto>{

	@Override public void close() {
    }
	
    @Override public void configure(Map<String, ?> arg0, boolean arg1) {
    }
    
    @Override
    public ConsumerInfoDto deserialize(String arg0, byte[] arg1) {
        ObjectMapper mapper = new ObjectMapper();
        ConsumerInfoDto user = null;
        try {
            user = mapper.readValue(arg1, ConsumerInfoDto.class);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return user;
    }
}
