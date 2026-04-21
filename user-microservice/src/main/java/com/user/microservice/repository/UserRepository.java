package com.user.microservice.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.user.microservice.entity.User;

@Repository
public interface UserRepository extends MongoRepository<User, String> {

}
