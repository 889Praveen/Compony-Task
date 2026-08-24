package com.efive.formmaster.formmaster.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.efive.formmaster.formmaster.entity.Users;



@Repository
public interface ForgotPasswordRepository extends JpaRepository<Users, Integer> {

    Optional<Users> findByEmail( String email);

}