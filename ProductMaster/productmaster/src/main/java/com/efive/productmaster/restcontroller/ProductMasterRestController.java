package com.efive.productmaster.restcontroller;

import java.io.File;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.efive.productmaster.dto.ProductMasterRequestDto;
import com.efive.productmaster.service.ProductMasterService;

import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("api")
public class ProductMasterRestController {



	@Autowired
	ProductMasterService service;


	@PostMapping("/createproduct")
	public ResponseEntity<?> create(@RequestBody ProductMasterRequestDto dto,HttpSession sess) {
		
		try {
			if(sess.getAttribute("email") !=null) {
			String msg = service.insert(dto);
			
			if (msg.equals("Inserted")) {
				return ResponseEntity.status(HttpStatus.CREATED).body(msg);
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(msg);
			}
		}else {
			return ResponseEntity.status(401).body(null);
		}
		} catch (Exception e) {
	
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("INTERNAL SERVER ERROR !");
		}

	}

	@PostMapping("/upload")
	public String uploadImage(@RequestParam("image") MultipartFile file) {

		try {
			if (file.isEmpty()) {
				return "No file selected!";
			}

			String uploadDir = "D:/uploads/images/";

			File folder = new File(uploadDir);
			if (!folder.exists()) {
				folder.mkdirs();
			}

			String originalName = file.getOriginalFilename();
			if (originalName == null) {
				return "Invalid file!";
			}

			String cleanName = originalName.replaceAll("[^a-zA-Z0-9\\.\\-]", "_");
			String fileName = System.currentTimeMillis() + "_" + cleanName;

			File dest = new File(uploadDir, fileName);
			file.transferTo(dest);

			return fileName;

		} catch (Exception e) {
			e.printStackTrace();
			return e.getMessage();
		}
	}

	@PostMapping("/update")
	public ResponseEntity<String> update(@RequestBody ProductMasterRequestDto dto,HttpSession sess) {
		
		try {
			if(sess.getAttribute("email") != null) {
		String msg = service.update(dto);
		
		if (msg.equals("update")) {
			return ResponseEntity.status(HttpStatus.CREATED).body(msg);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(msg);
		}
		}else {
			return ResponseEntity.status(401).body(null);
		}
		}catch(Exception e)
		{
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Internal Server Error !");
		}
	}

	@PostMapping("/delete/{id}")
	public ResponseEntity<String> deleteproduct(@PathVariable("id") int id,HttpSession sess)
	{
		try {
			if(sess.getAttribute("email") != null) {
			String msg=service.delete(id);
       		if(msg.equals("delete"))
       		{
       			return ResponseEntity.status(HttpStatus.CREATED).body(msg);
       		}
       		else
       		{
       			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(msg);
       		}
		}else {
			return ResponseEntity.status(401).body(null);
		}
		}catch(Exception e){
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Internal Server Error !");
		}
	}
	
	
	
	
	/*
	 * @PostMapping("/display") public List<Map<String, Object>> display(HttpSession
	 * sess) { if(sess.getAttribute("email") !=null) { return service.Display(); }
	 * return null; }
	 */

	
	
	
	@PostMapping("/display")
	public ResponseEntity<List<Map<String, Object>>> display(HttpSession sess) {
	    
	    if (sess.getAttribute("email") != null) {
	        List<Map<String, Object>> data = service.Display();
	        return ResponseEntity.ok(data); 
	    }
	   
	    return ResponseEntity.status(401).body(null);
	}

}
