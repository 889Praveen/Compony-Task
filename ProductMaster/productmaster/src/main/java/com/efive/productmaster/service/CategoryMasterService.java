package com.efive.productmaster.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.efive.productmaster.dto.CategoryMasterRequestDto;
import com.efive.productmaster.entity.CategoryMaster;
import com.efive.productmaster.repository.CategoryMasterRepositor;

@Service
public class CategoryMasterService {

	@Autowired
	CategoryMasterRepositor cateMasterRepository;

	public String caretecategory(CategoryMasterRequestDto dto) {

		String name = dto.getCategoryname().trim();
		String description = dto.getCategorydescription().trim();

		
	    if(cateMasterRepository.existsByCategoryname(dto.getCategoryname().toLowerCase().trim()))
	    {
	    	return "Category Already Exesting..!";
	    }
	    
		if (dto.getCategoryname() == null || dto.getCategoryname().trim().isEmpty()) {
			return "Please Enter Category Name!";
		}

		if (name.length() < 3 || name.length() > 50) {
			return "Category Name must be between 3 and 50 characters!";
		}

		String nameRegex = "^[A-Za-z ]+$";

		if (!name.matches(nameRegex)) {
			return "Category Name must contain only letters and spaces!";
		}

		if (dto.getCategorydescription() == null || dto.getCategorydescription().trim().isEmpty()) {
			return "Please Enter Description!";
		}

		if (description.length() < 5 || description.length() > 200) {
			return "Description must be between 5 and 200 characters!";
		}

		/*
		 * String descRegex = "^[A-Za-z0-9 ,.]+$";
		 * 
		 * if (!description.matches(descRegex)) { return
		 * "Description contains invalid characters!"; }
		 */

		
		CategoryMaster categorymaster = new CategoryMaster();
		categorymaster.setActive(dto.getActive());
		categorymaster.setCategoryname(dto.getCategoryname());
		categorymaster.setDescription(dto.getCategorydescription());
		cateMasterRepository.save(categorymaster);

		return "createcategary";

	}

	public List<CategoryMaster> getCategoryAll() {
		return cateMasterRepository.findAll();
	}

	public String updateCategoryMaster(CategoryMasterRequestDto dto) {		
		
		  CategoryMaster category =cateMasterRepository.findById(dto.getCategoryid()).orElse(null);
		  category.setActive(dto.getActive());
		  category.setCategoryname(dto.getCategoryname());
		  category.setDescription(dto.getCategorydescription());
		  cateMasterRepository.save(category);
		return "update";
	}

	public String deleteUsers(CategoryMasterRequestDto dto) {
	
	  cateMasterRepository.deleteById(dto.getCategoryid());
	  return "delete";	
	}

}
