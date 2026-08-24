package com.efive.formmaster.formmaster.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Module_Master
{
    @Id
	private int id;
    private String module_name;
    private int active;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getModule_name() {
		return module_name;
	}
	public void setModule_name(String module_name) {
		this.module_name = module_name;
	}
	public int getActive() {
		return active;
	}
	public void setActive(int active) {
		this.active = active;
	}
  
    
}