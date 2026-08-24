package com.efive.productmaster.restcontroller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.efive.productmaster.dto.SubCategoryMasterRequestDto;
import com.efive.productmaster.entity.CategoryMaster;
import com.efive.productmaster.entity.SubCategoryMaster;
import com.efive.productmaster.service.SubCategoryMasterService;

import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("api")
public class SubCategoryMasterRestController {

	@Autowired
	SubCategoryMasterService subcategorymasterservice;

	@PostMapping("/subcategorysave")
	public ResponseEntity<String> subCategorySave(@RequestBody SubCategoryMasterRequestDto dto, HttpSession sess) {
		try {
			if (sess.getAttribute("email") != null) {
				String subcategory = subcategorymasterservice.SubCategory(dto);
				if (subcategory.equals("sub")) {
					return ResponseEntity.status(HttpStatus.CREATED).body(subcategory);
				} else {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(subcategory);
				}
			} else {
				return ResponseEntity.status(401).body("Session");
			}
		} catch (Exception e) {
			e.printStackTrace();
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Internal Server Error");
		}
	}

	@PostMapping("/categoryget")
	public ResponseEntity<List<CategoryMaster>> subCategoryMaster(HttpSession sess) {
		try {
			if (sess.getAttribute("email") != null) {
				return subcategorymasterservice.getAllCategory();
			} else {
				return ResponseEntity.status(401).body(null);
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
		}

	}

	@PostMapping("/subcategorydisplay")
	public ResponseEntity<List<SubCategoryMaster>> Display(HttpSession sess) {
		try {
			if (sess.getAttribute("email") != null) {
				List<SubCategoryMaster> list = subcategorymasterservice.DataDisplay();
				return ResponseEntity.ok(list);
			} else {
				return ResponseEntity.status(401).body(null);
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
		}
	}

	@PostMapping("/updateSubCat")
	public ResponseEntity<String> updateSubCategory(@RequestBody SubCategoryMasterRequestDto dto, HttpSession sess) {
		try {
			if (sess.getAttribute("email") != null) {
				String updateMessage = subcategorymasterservice.Update(dto);
				if (updateMessage.equalsIgnoreCase("update")) {
					return ResponseEntity.status(HttpStatus.CREATED).body(updateMessage);
				} else {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(updateMessage);
				}
			} else {
				return ResponseEntity.status(401).body(null);
			}
		} catch (Exception e) {
			e.printStackTrace();
			ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Internal Server Error");
		}
		return null;
	}

	@PostMapping("/deletesub")
	public ResponseEntity<String> subCategorydelete(@RequestBody SubCategoryMasterRequestDto dto, HttpSession sess) {
		try {
			if (sess.getAttribute("email") != null) {
				String deleteMessage = subcategorymasterservice.delete(dto);
				if (deleteMessage.equals("delete")) {
					return ResponseEntity.status(HttpStatus.CREATED).body(deleteMessage);
				} else {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(deleteMessage);
				}
			} else {
				return ResponseEntity.status(401).body(null);
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Internal Server Error");
		}
	}

}