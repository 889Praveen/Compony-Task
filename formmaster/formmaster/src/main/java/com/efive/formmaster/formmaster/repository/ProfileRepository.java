package com.efive.formmaster.formmaster.repository;

import java.util.List;
import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.efive.formmaster.formmaster.entity.Users;

@Repository
public interface ProfileRepository extends JpaRepository<Users, Integer> {
	
	@Query(value = """
		    SELECT
		        u.valid_to,
		        u.valid_from,
		        u.contact_no,
		        u.email,
		        u.last_name,
		        u.first_name,
		        u.images,
		        u.gender,
		        r.role
		    FROM users u
		    INNER JOIN role r ON u.role_id = r.id
		    WHERE u.id = :userid
		    """, nativeQuery = true)
		List<Map<String, Object>> profile(@Param("userid") int userid);
	
	
	
	@Query(value = "SELECT id, first_name, last_name, email, password, contact_no, gender, valid_from, valid_to, active, images, role_id FROM users WHERE email = :username LIMIT 1", nativeQuery = true)
	Users findUserByUsername(@Param("username") String username);
}