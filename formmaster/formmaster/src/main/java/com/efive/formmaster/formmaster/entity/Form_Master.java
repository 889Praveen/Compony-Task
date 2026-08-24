package com.efive.formmaster.formmaster.entity;

import java.sql.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Form_Master
{
	@Id
	private int id;
	private String form_no;
	private String title_text_english;
	private String alias_name;
	private int module_id;
	private int characteristic_id;
	private int sub_characteristic_id;
	private String recurrence;
	private String start_month;
	private int compliance_period;
	private Date effective_date;
	private String text_english;
	private int active;
    private int created_by;
    private int update_by;
	
    public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getForm_no() {
		return form_no;
	}
	public void setForm_no(String form_no) {
		this.form_no = form_no;
	}
	public String getTitle_text_english() {
		return title_text_english;
	}
	public void setTitle_text_english(String title_text_english) {
		this.title_text_english = title_text_english;
	}
	public String getAlias_name() {
		return alias_name;
	}
	public void setAlias_name(String alias_name) {
		this.alias_name = alias_name;
	}
	public int getModule_id() {
		return module_id;
	}
	public void setModule_id(int module_id) {
		this.module_id = module_id;
	}
	public int getCharacteristic_id() {
		return characteristic_id;
	}
	public void setCharacteristic_id(int characteristic_id) {
		this.characteristic_id = characteristic_id;
	}
	public int getSub_characteristic_id() {
		return sub_characteristic_id;
	}
	public void setSub_characteristic_id(int sub_characteristic_id) {
		this.sub_characteristic_id = sub_characteristic_id;
	}
	public String getRecurrence() {
		return recurrence;
	}
	public void setRecurrence(String recurrence) {
		this.recurrence = recurrence;
	}
	public String getStart_month() {
		return start_month;
	}
	public void setStart_month(String start_month) {
		this.start_month = start_month;
	}
	public int getCompliance_period() {
		return compliance_period;
	}
	public void setCompliance_period(int compliance_period) {
		this.compliance_period = compliance_period;
	}
	public Date getEffective_date() {
		return effective_date;
	}
	public void setEffective_date(Date effective_date) {
		this.effective_date = effective_date;
	}
	public String getText_english() {
		return text_english;
	}
	public void setText_english(String text_english) {
		this.text_english = text_english;
	}
	public int getActive() {
		return active;
	}
	public void setActive(int active) {
		this.active = active;
	}

	public int getCreated_by() {
		return created_by;
	}
	public void setCreated_by(int created_by) {
		this.created_by = created_by;
	}
	public int getUpdate_by() {
		return update_by;
	}
	public void setUpdate_by(int update_by) {
		this.update_by = update_by;
	}
	
    
    
}