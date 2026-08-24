package com.efive.formmaster.formmaster.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "mst_form_response_detail")
public class FormResponseDetailMaster {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer detailid;

    private Integer responseid;

    private Integer questionid;

    private String answer;
}