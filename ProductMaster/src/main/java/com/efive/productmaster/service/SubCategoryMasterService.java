package com.efive.productmaster.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.efive.productmaster.dto.SubCategoryMasterRequestDto;
import com.efive.productmaster.entity.CategoryMaster;
import com.efive.productmaster.entity.SubCategoryMaster;
import com.efive.productmaster.repository.CategoryMasterRepositor;
import com.efive.productmaster.repository.SubCategoryMasterRepository;

@Service
public class SubCategoryMasterService {

	@Autowired
	CategoryMasterRepositor categorymasterrepository;

	@Autowired
	SubCategoryMasterRepository subcategorymasterrepository;

	public String SubCategory(SubCategoryMasterRequestDto dto) {

		if (!categorymasterrepository.existsByActive("Yes")) {
			return "Category not found!";
		}

		if (dto.getCategoryname() == "") {
			return "Please Select Category !";
		}

		if (dto.getSubcategoryname() == null) {
			return " Subcategory  required*";
		}

		if (!dto.getSubcategoryname().trim().matches("^[a-zA-Z0-9 ]{3,50}$")) {
			return "Invalid Subcategory Name! (3-50 chars, no special characters)";
		}

		if (dto.getDescription() == "") {
			return " Description required*";
		}

		if (dto.getDescription().length() > 255) {
			return "Description is too long! (Max 255 chars)";
		}

		CategoryMaster category = categorymasterrepository.findById(dto.getCategoryid()).orElse(null);

		boolean bool = subcategorymasterrepository
				.existsBySubcategorynameIgnoreCaseAndCategory_Id(dto.getSubcategoryname().trim(), dto.getCategoryid());

		if (bool) {
			return "SubCategory already exists in this Category!!";
		}

		SubCategoryMaster sub = new SubCategoryMaster();
		sub.setSubcategoryname(dto.getSubcategoryname().trim());
		sub.setActive(dto.getActive());
		sub.setDescription(dto.getDescription());
		sub.setCategory(category);

		try {
			subcategorymasterrepository.save(sub);
			return "sub";
		} catch (Exception e) {
			return "SubCategory already exists in this Category!";
		}
	}

	
	
	
	
	
	public ResponseEntity<List<CategoryMaster>> getAllCategory() {
		try {
			List<CategoryMaster> CategoryList = categorymasterrepository.findAll();

			if (!CategoryList.isEmpty()) {
				return ResponseEntity.status(HttpStatus.CREATED).body(CategoryList);
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
		}
	}

	public List<SubCategoryMaster> DataDisplay() {

		return subcategorymasterrepository.findAll();
	}

	
	
	
	
	public String Update(SubCategoryMasterRequestDto dto) {

		SubCategoryMaster sub = subcategorymasterrepository.findById(dto.getSubcategoryid()).orElse(null);

		CategoryMaster category = categorymasterrepository.findById(dto.getCategoryid()).orElse(null);

		if (!categorymasterrepository.existsByActive("Yes")) {
			return "Category not found!";
		}

		if (dto.getCategoryname() == "") {
			return "Please Select Category !";
		}

		if (dto.getSubcategoryname() == null) {
			return " Subcategory  required*";
		}

		if (!dto.getSubcategoryname().matches("^[a-zA-Z0-9 ]{3,50}$")) {
			return "Invalid Subcategory Name! (3-50 chars, no special characters)";
		}

		if (dto.getDescription() == "") {
			return " Description required*";
		}

		if (dto.getDescription().length() > 255) {
			return "Description is too long! (Max 255 chars)";
		}

		boolean bool = subcategorymasterrepository.existsBySubcategorynameIgnoreCaseAndCategory_IdAndSubcategoryidNot(
				 dto.getSubcategoryname().trim(), dto.getCategoryid(), dto.getSubcategoryid());

		if (bool) {
			return "SubCategory already exists in this Category!!";
		}
		sub.setCategory(category);
		sub.setActive(dto.getActive());
		sub.setSubcategoryname(dto.getSubcategoryname().trim());
		sub.setDescription(dto.getDescription());

		subcategorymasterrepository.save(sub);

		return "update";
	}

	
	
	
	
	public String delete(SubCategoryMasterRequestDto dto) {

		subcategorymasterrepository.deleteById(dto.getSubcategoryid());
		return "delete";

	}

}