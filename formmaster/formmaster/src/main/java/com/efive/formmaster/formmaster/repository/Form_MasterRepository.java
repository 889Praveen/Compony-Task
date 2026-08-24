package com.efive.formmaster.formmaster.repository;

import java.util.Date;
import java.util.List;
import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.efive.formmaster.formmaster.entity.Form_Master;

import jakarta.transaction.Transactional;

@Repository
public interface Form_MasterRepository extends JpaRepository<Form_Master, Integer> {

	@Modifying
	@Transactional
	@Query(value = """
			INSERT INTO form_master(form_no, title_text_english, alias_name, active, module_id, characteristic_id,
			 sub_characteristic_id, recurrence, start_month, compliance_period, effective_date, text_english, created_by)
			  VALUES( :form_no, :title_text_english, :alias_name, :active, :module_id, :characteristic_id,
			  :sub_characteristic_id, :recurrence, :start_month, :compliance_period, :effective_date, :text_english, :created_by);
			""", nativeQuery = true)
	int InsertForm(@Param("form_no") String form_no, @Param("title_text_english") String title_text_english,
			@Param("alias_name") String alias_name, @Param("active") int active, @Param("module_id") int module_id,
			@Param("characteristic_id") int characteristic_id,
			@Param("sub_characteristic_id") int sub_characteristic_id, @Param("recurrence") String recurrence,
			@Param("start_month") String start_month, @Param("compliance_period") int compliance_period,
			@Param("effective_date") Date effective_date, @Param("text_english") String text_english,
			@Param("created_by") int created_by);

	@Query(value = """
			SELECT form_no
			FROM form_master
			ORDER BY id DESC
			LIMIT 1
			""", nativeQuery = true)
	String getLastFormNo();

	@Modifying
	@Transactional
	@Query(value = """
			UPDATE form_master
			SET form_no = :form_no
			WHERE id = :id
			""", nativeQuery = true)
	int updateFormNo(@Param("id") int id, @Param("form_no") String form_no);

	@Transactional
	@Query(value = """
			SELECT
			id,module_name FROM module_master
			""", nativeQuery = true)
	List<Map<String, Object>> getModuleName();

	@Transactional
	@Query(value = """
			SELECT
			id,module_id,characteristic_name
			FROM characteristic_master WHERE module_id = :moduleId
			""", nativeQuery = true)
	List<Map<String, Object>> getCharacteristic(@Param("moduleId") int moduleId);

	@Transactional
	@Query(value = """
			SELECT
			id,characteristic_id,sub_characteristic_name
			FROM sub_characteristic_master WHERE characteristic_id = :characteristicId
			""", nativeQuery = true)
	List<Map<String, Object>> getSubCharacteristic(@Param("characteristicId") int characteristicId);

	@Transactional
	@Query(value = """
			SELECT
			recurranceid,recurrancename
			FROM recurrance_master
			""", nativeQuery = true)
	List<Map<String, Object>> getRecurrence();

	@Transactional
	@Query(value = """
			SELECT
			monthid,monthname FROM month_master
			""", nativeQuery = true)
	List<Map<String, Object>> getStartMonth();

	@Query(value = """
			SELECT
			MAX(f.id) FROM
			form_master f
			""", nativeQuery = true)
	Integer getLastFormId();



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
		                    'required_answer', COALESCE(q.required_answer, 0),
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

	@Modifying
	@Transactional
	@Query(value = """
			UPDATE form_master
			SET
			title_text_english = :title,
			alias_name = :alias,
			module_id = :moduleId,
			characteristic_id = :characteristicId,
			sub_characteristic_id = :subCharacteristicId,
			recurrence = :recurrence,
			start_month = :startMonth,
			compliance_period = :compliancePeriod,
			effective_date = :effectiveDate,
			text_english = :textEnglish,
			active = :active,
			update_by = :update_by
			WHERE id = :id
			""", nativeQuery = true)
	int updateForm(@Param("id") int id, @Param("title") String title, @Param("alias") String alias,
			@Param("moduleId") int moduleId, @Param("characteristicId") int characteristicId,
			@Param("subCharacteristicId") int subCharacteristicId, @Param("recurrence") String recurrence,
			@Param("startMonth") String startMonth, @Param("compliancePeriod") String compliancePeriod,
			@Param("effectiveDate") java.sql.Date date, @Param("textEnglish") String textEnglish,
			@Param("active") int active, @Param("update_by") int update_by);

	
	
	@Modifying
	@Transactional
	@Query(value = """
	        DELETE FROM mst_question_option
	        WHERE questionid IN (
	            SELECT questionid
	            FROM mst_form_question
	            WHERE formid = :formId
	        )
	        """, nativeQuery = true)
	int deleteQuestionOptions(@Param("formId") int formId);

	@Modifying
	@Transactional
	@Query(value = """
	        DELETE FROM mst_form_question
	        WHERE formid = :formId
	        """, nativeQuery = true)
	int deleteQuestions(@Param("formId") int formId);

	@Modifying
	@Transactional
	@Query(value = """
	        DELETE FROM form_master
	        WHERE id = :formId
	        """, nativeQuery = true)
	int deleteForm(@Param("formId") int formId);
	
	
	@Query(value =
		    "SELECT * FROM mst_form_question WHERE formid = :formId",
		    nativeQuery = true)
	List<Map<String, Object>> getQuestionsByFormId(
		        @Param("formId") Integer formId);
	
	
}