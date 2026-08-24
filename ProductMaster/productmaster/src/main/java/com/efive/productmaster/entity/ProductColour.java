package com.efive.productmaster.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="productcolour")
public class ProductColour
{
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int productcolourid;
	private String productcolour;
	
	public int getProductcolourid() {
		return productcolourid;
	}
	public void setProductcolourid(int productcolourid) {
		this.productcolourid = productcolourid;
	}
	public String getProductcolour() {
		return productcolour;
	}
	public void setProductcolour(String productcolour) {
		this.productcolour = productcolour;
	}
	
	
}	