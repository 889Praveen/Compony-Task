package com.efive.formmaster.formmaster.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.efive.formmaster.formmaster.entity.Users;
@Repository
public interface IndexRepository extends JpaRepository<Users, Integer> {
	/*@Query(value = "SELECT id, first_name, last_name, email, password, contact_no, gender, valid_from, valid_to, active, images, role_id, created_by FROM users WHERE email = :username LIMIT 1", nativeQuery = true)
	Users findUserByUsername(@Param("username") String username);
	*/
	
	@Query(value = """
			SELECT id, first_name, last_name, email, password, contact_no,
			gender, valid_from, valid_to, active, images, role_id
			FROM users
			WHERE email = :username
			AND active = 1
			LIMIT 1
			""", nativeQuery = true)
			Users findUserByUsername(@Param("username") String username);
	
	@Query(value = """
	        SELECT r.role
	        FROM role r
	        JOIN users u ON u.role_id = r.id
	        WHERE u.email = :username
	        """, nativeQuery = true)
	String findRoleByUsername(@Param("username") String username);
}