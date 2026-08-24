package com.efive.productmaster.restcontroller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.efive.productmaster.dto.CategoryMasterRequestDto;
import com.efive.productmaster.entity.CategoryMaster;
import com.efive.productmaster.service.CategoryMasterService;

import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("api")
public class CategoryRestController {

	@Autowired
	CategoryMasterService categorymasterservice;

	@PostMapping("/categorysave")
	public ResponseEntity<String> categorymaster(@RequestBody CategoryMasterRequestDto dto, HttpSession sess) {

		try {

			if (sess.getAttribute("email") != null) {
				String categoryMessage = categorymasterservice.caretecategory(dto);

				if (categoryMessage.equals("createcategary")) {

					return ResponseEntity.status(HttpStatus.CREATED).body(categoryMessage);
				} else {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(categoryMessage);
				}

			} else {
				return ResponseEntity.status(401).body(null);
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Internal Server Error");
		}
	}

	@PostMapping("/getdata")
	public ResponseEntity<List<CategoryMaster>> findCategory(HttpSession sess) {
		try {
			if (sess.getAttribute("email") != null) {
				List<CategoryMaster> list = categorymasterservice.getCategoryAll();
				return ResponseEntity.ok(list);
			} else {
				return ResponseEntity.status(401).body(null);
			}
		} catch (Exception e) {
			e.printStackTrace();
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
		}
	}

	@PostMapping("/updateCat")
	public ResponseEntity<String> updateCategoryMaster(@RequestBody CategoryMasterRequestDto dto, HttpSession sess) {

		try {

			if(sess.getAttribute("email") != null)
			{
			String upCategory = categorymasterservice.updateCategoryMaster(dto);

			if ("update".equals(upCategory)) {

				return ResponseEntity.status(HttpStatus.CREATED).body(upCategory);
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(upCategory);
			}
		}else
		{
			return ResponseEntity.status(401).body("Session");
		}

		} catch (Exception e) {
			e.printStackTrace();
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Internal Server Error..!");
		}

	}

	@PostMapping("/deletUsers")
	public ResponseEntity<String> deleteUsers(@RequestBody CategoryMasterRequestDto dto,HttpSession sess) {

		try {
			if(sess.getAttribute("email") != null )
			{
		String delUserMessage = categorymasterservice.deleteUsers(dto);
		if ("delete".equals(delUserMessage)) {
			return ResponseEntity.status(HttpStatus.CREATED).body(delUserMessage);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(delUserMessage);
		}
			}else
			{
				return ResponseEntity.status(401).body("Session");
			}
		}catch(Exception e)
		{
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Internal Server Error  !");
		}

	}

	@PostMapping("/logout")
	public ResponseEntity<String> logout(HttpSession session) {
		session.invalidate();
		return ResponseEntity.ok("logout");
	}



}