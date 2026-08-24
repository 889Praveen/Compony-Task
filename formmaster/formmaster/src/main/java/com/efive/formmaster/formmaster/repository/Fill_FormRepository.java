package com.efive.formmaster.formmaster.repository;

import java.util.List;
import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.efive.formmaster.formmaster.entity.FormResponseMaster;
import com.efive.formmaster.formmaster.entity.Users;

@Repository
public interface Fill_FormRepository extends JpaRepository<FormResponseMaster, Integer> {

	@Query(value = "SELECT id, first_name, last_name, email, password, contact_no, gender, valid_from, valid_to, active, images, role_id, created_by FROM users WHERE email = :username LIMIT 1", nativeQuery = true)
	Users findUserByUsername(@Param("username") String username);
	
	@Query(value = """
		    SELECT 
		        fm.id, fm.form_no, fm.title_text_english, fm.alias_name,
		        fm.module_id, fm.characteristic_id, fm.sub_characteristic_id,
		        fm.recurrence, fm.start_month, fm.compliance_period,
		        fm.effective_date, fm.active, fm.text_english,
		        fm.created_by, fm.created_date, fm.update_by,
		        
		        COALESCE(
		            (SELECT JSON_ARRAYAGG(
		                JSON_OBJECT(
		                    'questionlabel',     q.questionlabel,
		                    'questionname',      q.questionname,
		                    'description',       q.description,
		                    'answertypeid',      q.answertypeid,
		                    'answertypename',    COALESCE(at.answertypename, 'Unknown'),
		                    'required_answer',   COALESCE(q.active, 0),
		                    'options', COALESCE(
		                        (SELECT JSON_ARRAYAGG(JSON_OBJECT('optiontext', o.optiontext))
		                         FROM mst_question_option o 
		                         WHERE o.questionid = q.questionid), 
		                        JSON_ARRAY()
		                    )
		                )
		             )
		             FROM mst_form_question q
		             LEFT JOIN mst_answer_type at ON at.answertypeid = q.answertypeid
		             WHERE q.formid = fm.id
		            ), 
		            JSON_ARRAY()
		        ) AS questions
		        
		    FROM form_master fm
		    WHERE fm.created_by = :adminId
		    ORDER BY fm.created_date DESC
		    """, nativeQuery = true)
		List<Map<String, Object>> getFromDataInRepository(@Param("adminId") int adminId);
/*
	@Query(value = """
		    SELECT id, title_text_english, text_english
		    FROM form_master
		    WHERE active = 1
		    AND NOT EXISTS (
		        SELECT 1 FROM mst_form_response fr
		        WHERE fr.formid = form_master.id
		        AND fr.userid = :userId
		    )
		    """, nativeQuery = true)
		List<Map<String, Object>> getFormDropDownRepository(@Param("userId") int userId);
*/
	
	@Query(value = """
		    SELECT fm.id,
		           fm.title_text_english,
		           fm.text_english
		    FROM form_master fm
		    WHERE fm.active = 1
		      AND NOT EXISTS (
		            SELECT 1
		            FROM mst_form_response fr
		            WHERE fr.formid = fm.id
		            AND fr.userid = :userId
		      )
		    ORDER BY fm.id DESC
		    """, nativeQuery = true)
		List<Map<String, Object>> getFormDropDownRepository(@Param("userId") int userId);
	
	@Query(value = """
		    SELECT COUNT(*)
		    FROM mst_form_response
		    WHERE formid = :formId
		      AND userid = :userId
		    """, nativeQuery = true)
		Long countByFormIdAndUserId(@Param("formId") Integer formId,
		                            @Param("userId") Integer userId);


	
	@Query(value = "SELECT optiontext FROM mst_question_option WHERE questionid = :questionId", nativeQuery = true)
	List<String> getOptionsByQuestionId(@Param("questionId") Integer questionId);


}
