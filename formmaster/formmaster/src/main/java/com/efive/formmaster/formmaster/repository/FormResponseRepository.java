package com.efive.formmaster.formmaster.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.efive.formmaster.formmaster.entity.FormResponseMaster;

import jakarta.transaction.Transactional;

@Repository
public interface FormResponseRepository
        extends JpaRepository<FormResponseMaster, Integer> {

    @Modifying
    @Transactional
    @Query(value = """
            INSERT INTO mst_form_response
            (
                formid,
                userid,
                created_date
            )
            VALUES
            (
                :formid,
                :userid,
                NOW()
            )
            """, nativeQuery = true)
    int saveResponse(
            @Param("formid") Integer formid,
            @Param("userid") Integer userid);

    @Query(value = """
            SELECT MAX(responseid)
            FROM mst_form_response
            """, nativeQuery = true)
    Integer getLastResponseId();
}