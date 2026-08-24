package com.efive.formmaster.formmaster.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "mst_form_question")
@Data
public class FormQuestionMaster {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String questionlabel;
    private String questionname;
    private String description;
    private Integer answertypeid;
    //private Integer required_answer;
    
    @Column(name="validation_type")
    private String validationType;

    @Column(name="validation_answer")
    private Integer validationAnswer;
}