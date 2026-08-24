package com.efive.formmaster.formmaster.repository;

import java.util.List;
import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.efive.formmaster.formmaster.entity.FormResponseMaster;

@Repository
public interface Completed_FormsRepository extends JpaRepository<FormResponseMaster, Integer> {

    @Query(value = """
            SELECT
                r.responseid,
                DATE_FORMAT(r.created_date,'%d-%m-%Y') AS completed_date,
                f.form_no,
                f.title_text_english AS form_name,
                u.first_name
            FROM mst_form_response r
            INNER JOIN form_master f
                ON f.id = r.formid
            INNER JOIN users u
                ON u.id = r.userid
            WHERE r.userid = :userid
            ORDER BY r.created_date DESC
            """, nativeQuery = true)
    List<Map<String, Object>> getCompletedForms(
            @Param("userid") Integer userid);

	
	/*
	 * @Query(value =
	 * "SELECT id, first_name, last_name, email, password, contact_no, gender, valid_from, valid_to, active, images, role_id FROM users WHERE email = :username LIMIT 1"
	 * , nativeQuery = true) Users findUserByUsername(@Param("username") String
	 * username);
	 */
	
	@Query(value="""
			SELECT
			q.question,
			a.answer
			FROM form_response_answer a
			JOIN form_question q
			ON q.question_id=a.question_id
			WHERE a.responseid=:responseId
			""",nativeQuery=true)

			List<Map<String,Object>> getPreview(@Param("responseId") Integer responseId);
	
	@Query(value = """
		    SELECT 
		        q.questionlabel,
		        q.questionname,
		        q.answertypeid,
		        d.answer
		    FROM mst_form_response_detail d
		    JOIN mst_form_question q ON q.questionid = d.questionid
		    WHERE d.responseid = :responseId
		    """, nativeQuery = true)
		List<Map<String, Object>> getPreviewByResponseId(@Param("responseId") Integer responseId);
}