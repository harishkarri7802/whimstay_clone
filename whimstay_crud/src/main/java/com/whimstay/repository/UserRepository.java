package com.whimstay.repository;

import com.whimstay.dto.UserDto;
import com.whimstay.dto.UserInternalDto;
import com.whimstay.entity.User;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends MongoRepository<User,String> {
    Optional<User> findByEmail(String email);
    @Query("{ 'email' : ?0 }")
    Optional<User> findUserByEmail(String email);
    boolean existsByEmail(String email);
}
