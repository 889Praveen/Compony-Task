package com.efive.formmaster.formmaster.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.efive.formmaster.formmaster.entity.Users;

import jakarta.transaction.Transactional;

@Repository
public interface ChangePasswordRepository extends JpaRepository<Users, Integer> {

	@Query("SELECT u.password FROM Users u WHERE u.id = :userId")
    String findCurrentPassword(@Param("userId") Integer userId);

    @Modifying
    @Transactional
    @Query("UPDATE Users u SET u.password = :newPassword WHERE u.id = :userId")
    int updatePassword(@Param("userId") Integer userId, @Param("newPassword") String newPassword);

    @Query("SELECT u.email FROM Users u WHERE u.id = :userId")
    String getEmail(@Param("userId") Integer userId);
	
	
}