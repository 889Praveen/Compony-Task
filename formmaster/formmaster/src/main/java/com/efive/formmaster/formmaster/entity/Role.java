package com.efive.formmaster.formmaster.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Role{
	@Id 
	int id;
	String role;
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	
	
	
}