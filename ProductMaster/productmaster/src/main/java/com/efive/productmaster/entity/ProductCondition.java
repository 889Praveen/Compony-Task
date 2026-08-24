package com.efive.productmaster.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "productcondition")
public class ProductCondition {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "pcdid") 
    private int pcdid;

    @Column(name = "productcondition")
    private String productcondition;

	public int getPcdid() {
		return pcdid;
	}

	public void setPcdid(int pcdid) {
		this.pcdid = pcdid;
	}

	public String getProductcondition() {
		return productcondition;
	}

	public void setProductcondition(String productcondition) {
		this.productcondition = productcondition;
	}

}


