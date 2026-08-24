package com.efive.formmaster.formmaster.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.efive.formmaster.formmaster.entity.FormResponseDetailMaster;

import jakarta.transaction.Transactional;

@Repository
public interface FormResponseDetailRepository
        extends JpaRepository<FormResponseDetailMaster, Integer> {

    @Modifying
    @Transactional
    @Query(value = """
            INSERT INTO mst_form_response_detail
            (
                responseid,
                questionid,
                answer
            )
            VALUES
            (
                :responseid,
                :questionid,
                :answer
            )
            """, nativeQuery = true)
    int saveAnswer(
            @Param("responseid") Integer responseid,
            @Param("questionid") Integer questionid,
            @Param("answer") String answer);
}