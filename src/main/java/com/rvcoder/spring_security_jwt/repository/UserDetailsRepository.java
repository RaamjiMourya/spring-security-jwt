package com.rvcoder.spring_security_jwt.repository;

import com.rvcoder.spring_security_jwt.entity.UserDetailsEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface UserDetailsRepository extends JpaRepository<UserDetailsEntity,Integer> {

    @Query("SELECT u FROM UserDetailsEntity u WHERE u.email = :email")
    UserDetailsEntity findByUserName(@Param("email")String email);
    boolean existsByEmail(String email);
}
