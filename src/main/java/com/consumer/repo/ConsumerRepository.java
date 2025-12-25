package com.consumer.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.consumer.entity.ConsumerInfo;

@Repository
@EnableJpaRepositories
public interface ConsumerRepository extends CrudRepository<ConsumerInfo, Long>
{

    Optional<ConsumerInfo> findByUserId(String userId);

}
