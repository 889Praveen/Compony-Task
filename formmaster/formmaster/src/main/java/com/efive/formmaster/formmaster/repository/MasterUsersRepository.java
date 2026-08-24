package com.efive.formmaster.formmaster.repository;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.efive.formmaster.formmaster.entity.Users;

import jakarta.transaction.Transactional;

@Repository
public interface MasterUsersRepository extends JpaRepository<Users, Integer> {

	@Modifying
	@Query(value = "INSERT INTO users (active, role_id, valid_from, valid_to, contact_no, email, first_name, gender, last_name, password, images, created_by) "
			+ "VALUES (:active, :roleId, :validFrom, :validTo, :contactNo, :email, :firstName, :gender, :lastName, :password, :images, :createdBy)", nativeQuery = true)
	int insertUser(@Param("active") int active, @Param("roleId") int roleId, @Param("validFrom") String string,
			@Param("validTo") String string2, @Param("contactNo") String contactNo, @Param("email") String email,
			@Param("firstName") String firstName, @Param("gender") String gender, @Param("lastName") String lastName,
			@Param("password") String password, @Param("images") String images,@Param("createdBy") int createdBy);

	boolean existsByEmailAndActiveNot(String email, Integer active);
/*
	@Query(value = """
		    SELECT
		        u.id AS id,
		        u.active AS active,
		        r.role AS role,
		        u.role_id AS role_id,
		        u.first_name AS first_name,
		        u.last_name AS last_name,
		        u.email AS email,
		        u.contact_no AS contact_no,
		        u.gender AS gender,
		        u.valid_from AS valid_from,
		        u.valid_to AS valid_to,
		        u.images AS images
		    FROM users u
		    INNER JOIN role r ON u.role_id = r.id
		    WHERE u.active IN (0,1)
		      AND u.created_by = :adminId
		    ORDER BY u.id DESC
		    """, nativeQuery = true)
		List<Map<String, Object>> getUsers(@Param("adminId") int adminId);
*/
	@Query(value = """
		    SELECT
		        u.id AS id,
		        u.active AS active,
		        r.role AS role,
		        u.role_id AS role_id,
		        u.first_name AS first_name,
		        u.last_name AS last_name,
		        u.email AS email,
		        u.contact_no AS contact_no,
		        u.gender AS gender,
		        u.valid_from AS valid_from,
		        u.valid_to AS valid_to,
		        u.images AS images
		    FROM users u
		    INNER JOIN role r ON u.role_id = r.id
		    WHERE u.active IN (0,1)
		      AND (
		            u.created_by = :adminId
		            OR u.id = :adminId
		      )
		    ORDER BY u.id DESC
		    """, nativeQuery = true)
		List<Map<String, Object>> getUsers(@Param("adminId") int adminId);
	
	@Modifying
	@Transactional
	@Query(value = """
			UPDATE users
			SET
			    active = :active,
			    role_id = :role_id,
			    valid_from = :valid_from,
			    valid_to   = :valid_to,
			    contact_no = :contact_no,
			    email = :email,
			    first_name = :first_name,
			    gender = :gender,
			    last_name = :last_name,
			    images = :images,
			    updated_by = :updated_by
			WHERE id = :id
			""", nativeQuery = true)
	int edituser(@Param("id") int id, @Param("active") int active, @Param("role_id") int role_id,
			@Param("valid_from") String string, @Param("valid_to") String string2,
			@Param("contact_no") String contact_no, @Param("email") String email,
			@Param("first_name") String first_name, @Param("gender") String gender,
			@Param("last_name") String last_name,
			@Param("images") String images, @Param("updated_by") int updated_by);

	@Modifying
	@Transactional
	@Query(value = """
			UPDATE users
			 SET active=9
			 WHERE id=:id
			 """, nativeQuery = true)
	int deleteuserRepo(@Param("id") int id);

	
	
	/*
	@Query(value = """
			SELECT
			    u.id AS id,
			    u.active AS active,
			    r.role AS role,
			    u.role_id AS role_id,
			    u.first_name AS first_name,
			    u.last_name AS last_name,
			    u.email AS email,
			    u.contact_no AS contact_no,
			    u.gender AS gender,
			    u.valid_from AS valid_from,
			    u.valid_to AS valid_to,
			    u.images AS images
			FROM users u
			INNER JOIN role r ON u.role_id = r.id
			WHERE u.active IN (0,1)
			AND u.created_by = :adminId
			AND (
			    :search IS NULL
			    OR :search = ''
			    OR u.first_name LIKE CONCAT('%', :search, '%')
			    OR u.last_name LIKE CONCAT('%', :search, '%')
			    OR CONCAT(u.first_name, ' ', u.last_name) LIKE CONCAT('%', :search, '%')
			)
			AND (
			    :roleId IS NULL
			    OR :roleId = 0
			    OR u.role_id = :roleId
			)
			ORDER BY u.id DESC
			""", nativeQuery = true)
			List<Map<String, Object>> SearchUsers(
			    @Param("search") String search,
			    @Param("roleId") Integer roleId,
			    @Param("adminId") Integer adminId
			);
*/
	
	@Query(value = """
		    SELECT
		        u.id AS id,
		        u.active AS active,
		        r.role AS role,
		        u.role_id AS role_id,
		        u.first_name AS first_name,
		        u.last_name AS last_name,
		        u.email AS email,
		        u.contact_no AS contact_no,
		        u.gender AS gender,
		        u.valid_from AS valid_from,
		        u.valid_to AS valid_to,
		        u.images AS images
		    FROM users u
		    INNER JOIN role r ON u.role_id = r.id
		    WHERE u.active IN (0,1)
		      AND (
		            u.created_by = :adminId
		            OR u.id = :adminId
		      )
		      AND (
		            :search IS NULL
		            OR :search = ''
		            OR u.first_name LIKE CONCAT('%', :search, '%')
		            OR u.last_name LIKE CONCAT('%', :search, '%')
		            OR CONCAT(u.first_name, ' ', u.last_name) LIKE CONCAT('%', :search, '%')
		      )
		      AND (
		            :roleId IS NULL
		            OR :roleId = 0
		            OR u.role_id = :roleId
		      )
		    ORDER BY u.id DESC
		    """, nativeQuery = true)
		List<Map<String, Object>> SearchUsers(
		        @Param("search") String search,
		        @Param("roleId") Integer roleId,
		        @Param("adminId") Integer adminId
		);
	
	@Modifying
	@Transactional
	@Query(value = """
			UPDATE users
			SET images = 'default.jpg'
			WHERE id = :id
			""", nativeQuery = true)
	int removeimageRepo(@Param("id") int id);

	Optional<Users> findByEmail(String trim);
}
