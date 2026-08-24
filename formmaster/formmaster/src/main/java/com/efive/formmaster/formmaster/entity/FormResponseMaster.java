package com.efive.formmaster.formmaster.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "mst_form_response")
public class FormResponseMaster {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer responseid;

    private Integer formid;

    private Integer userid;
}