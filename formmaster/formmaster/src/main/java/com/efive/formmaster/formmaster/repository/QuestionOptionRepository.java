package com.efive.formmaster.formmaster.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.efive.formmaster.formmaster.entity.QuestionOption;

import jakarta.transaction.Transactional;

@Repository
public interface QuestionOptionRepository extends JpaRepository<QuestionOption, Integer> {
	@Repository
	public interface Question_OptionRepository extends JpaRepository<QuestionOption, Integer> {

		@Modifying
		@Transactional
		@Query(value = """
				    INSERT INTO question_option(
				        questionid,
				        optiontext
				    )
				    VALUES(
				        :questionid,
				        :option_text
				    )
				""", nativeQuery = true)
		int InsertOption(@Param("questionid") int questionid, @Param("option_text") String option_text);
	}

	@Modifying
	@Transactional
	@Query(value = """
			INSERT INTO mst_question_option
			(questionid, optiontext)
			VALUES
			(:questionId, :optionValue)
			""", nativeQuery = true)

	void InsertOption(@Param("questionId") Integer questionId, @Param("optionValue") String optionValue);

	@Query(value = "SELECT optiontext FROM mst_question_option WHERE questionid = :questionId", nativeQuery = true)
	List<String> getOptionsByQuestionId(@Param("questionId") Integer questionId);



	@Modifying
	@Transactional
	@Query(value =
	    "DELETE qo FROM mst_question_option qo " +
	    "INNER JOIN mst_form_question fq ON qo.questionid = fq.questionid " +
	    "WHERE fq.formid = :formId",
	    nativeQuery = true)
	int deleteOptionsByFormId(@Param("formId") Integer formId);

}