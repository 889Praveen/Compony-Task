package com.efive.formmaster.formmaster.repository;

import java.util.List;
import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.efive.formmaster.formmaster.entity.FormQuestionMaster;
import jakarta.transaction.Transactional;

@Repository
public interface FormQuestionRepository extends JpaRepository<FormQuestionMaster, Integer> {

    @Modifying
    @Transactional
    @Query(value = """
        INSERT INTO mst_form_question
        (
            formid,
            questionlabel,
            questionname,
            description,
            answertypeid,
            validation_type,
            validation_answer,
            required_answer
        )
        VALUES
        (
            :formid,
            :questionlabel,
            :questionname,
            :description,
            :answertypeid,
            :validationType,
            :validationAnswer,
            :required_answer
        )
        """, nativeQuery = true)
    void insertQuestion(
            @Param("formid") Integer formid,
            @Param("questionlabel") String questionlabel,
            @Param("questionname") String questionname,
            @Param("description") String description,
            @Param("answertypeid") Integer answertypeid,
            @Param("validationType") String validationType,
            @Param("validationAnswer") Integer validationAnswer,
            @Param("required_answer") Integer required_answer);

    @Query(value = """
            SELECT MAX(questionid)
            FROM mst_form_question
            """, nativeQuery = true)
    Integer getLastQuestionId();

    @Query(value = """
            SELECT *
            FROM mst_form_question
            WHERE formid = :formId
            """, nativeQuery = true)
    List<Map<String, Object>> getQuestionsByFormId(@Param("formId") Integer formId);

    @Modifying
    @Transactional
    @Query(value = """
            DELETE FROM mst_form_question
            WHERE formid = :formId
            """, nativeQuery = true)
    int deleteQuestionsByFormId(@Param("formId") Integer formId);
}