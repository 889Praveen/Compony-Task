package com.efive.productmaster.repository;


import java.util.Optional;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.efive.productmaster.entity.Users;


@Repository
public interface UserRepository extends JpaRepository<Users, Integer>
{

	boolean existsByEmail(String email);
	
    Optional<Users> findByUsername(String username);
    Optional<Users> findByEmail(String email);
	
}