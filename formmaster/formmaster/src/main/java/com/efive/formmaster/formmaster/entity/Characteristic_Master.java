package com.efive.formmaster.formmaster.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Characteristic_Master
{
    @Id
	private int id;
    private int module_id;
    private String characteristic_name;
    
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public int getModule_id() {
		return module_id;
	}
	public void setModule_id(int module_id) {
		this.module_id = module_id;
	}
	public String getCharacteristic_name() {
		return characteristic_name;
	}
	public void setCharacteristic_name(String characteristic_name) {
		this.characteristic_name = characteristic_name;
	}
    
    
    
	
}