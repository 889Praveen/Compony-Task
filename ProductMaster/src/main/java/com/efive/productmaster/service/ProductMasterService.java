
package com.efive.productmaster.service;


import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.efive.productmaster.dto.ProductMasterRequestDto;
import com.efive.productmaster.repository.ProductMasterRepository;

@Service
public class ProductMasterService {

	@Autowired
	ProductMasterRepository repo;

	public String insert(ProductMasterRequestDto dto) {

		if (dto.getProductname() == "") {
			return "Product Name is required* !";
		}

		if (!dto.getProductname().matches("^[a-zA-Z\\s]{3,100}$")) {
			return "Invalid Product Name (3-100 characters!)* !";
		}

		if (dto.getDescription() == "") {
			return "Description required* !";
		}

		if(dto.getDescription().length()<3 || dto.getDescription().length()>500)
		{
			return "Invalid Description (3-500 characters!)* !";
		}
		
		
		if (dto.getCategoryid() == null || dto.getCategoryid() <= 0) {
			return "Please select category* !";
		}

		if (dto.getSubid() <= 0) {
			return "Please select subcategory* !";
		}
		String price = dto.getPrice();

		if (price == null || price.trim().isEmpty()) {
			return "Price required* !";
		}

		if (!price.trim().matches("^\\d+(\\.\\d{1,2})?$")) { 
		    return "Only numbers allowed in Price (max 2 decimal)*"; 
		}


		double priceValue = Double.parseDouble(price);

		if (priceValue > 5000) {
			return "Price cannot be more than 5000";
		}

		if (dto.getManufacturedate().isEmpty()) {
			return "Manufacture date is required";
		}

		if (!dto.getManufacturedate().matches("^(0[1-9]|[12][0-9]|3[01])/(0[1-9]|1[0-2])/\\d{4}$")) {
			return "Invalid Manufacture Date: Use DD/MM/YYYY";
		}

		if (dto.getProductserialno() == "") {
			return "Product Serial No. cannot be empty* !";
		}

		if (!dto.getProductserialno().matches("^\\d{1,10}$")) {
			return "Produt SerialNo Only digits allowed (Max 10 digits)* !";
		}

		if (dto.getProductserialno().length() > 10) {
			return "Product Serial Number cannot be more than 10 Digit* !";
		}

		if (dto.getWarrantyandsupport() == "") {
			return " Warranty required* !";
		}

		if (!dto.getWarrantyandsupport().matches("^[a-zA-Z0-9\\s,.-]{5,500}$")) {
			return "Invalid Warranty (5-500 chars, no special symbols)* !";
		}

		
		if (dto.getImages() == null || dto.getImages().trim().isEmpty()) {
			return "Image required* !";
		}
		
	    
		if (dto.getPcdid() == null) {
			return "Please select Condition* !";
		}

		if (dto.getProductcolourids() == "") {
			return "Please Select ProductColour* !";
		}

		if (dto.getDiscount() == null || dto.getDiscount().isEmpty()) {
			return "Discount is required* !";
		}

		if (!dto.getDiscount().matches("^[0-9]+$")) {
			return "Discount must contain only numbers!";
		}

		try {
			Long discountValue = (long) Integer.parseInt(dto.getDiscount());
			if (discountValue > 100) {
				return "Discount cannot be more than 100%* !";
			}
		} catch (Exception e) {
			return "The discount Number is invalid or too large* !";
		}

		if (dto.getDatefrom() == null) {
			return "Select Valid From Date* !";
		}

		if (!dto.getDatefrom().matches("^\\d{2}/\\d{2}/\\d{4}$")) {
			return "Invalid 'From Date'. Please use DD/MM/YYYY* !";
		}

		if (dto.getDateto() == null) {
			return "Select Valid To Date* !";
		}

		if (!dto.getDateto().matches("^\\d{2}/\\d{2}/\\d{4}$")) {
			return "Invalid 'To Date'. Please use DD/MM/YYYY* !";
		}

		try {
			DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
			LocalDate fromDate = LocalDate.parse(dto.getDatefrom(), dtf);
			LocalDate toDate = LocalDate.parse(dto.getDateto(), dtf);

			if (fromDate.isAfter(toDate)) {
				return "From Date cannot be after To Date* !";
			}

			if (fromDate.isEqual(toDate)) {
				return "From Date and To Date cannot be the same* !";
			}

		} catch (Exception e) {
			return "Invalid Date Format* !";
		}
		try {
			repo.Insertsave(dto);
		} catch (Exception e) {
			e.printStackTrace();
			return "Insert Database Error! ";
		}
		return "Inserted";

	}

	public List<Map<String, Object>> Display() {

		return repo.Display();

	}

	public String update(ProductMasterRequestDto dto) {

		if (dto.getProductname() == "") {
			return "Product Name is required* !";
		}

		if (!dto.getProductname().matches("^[a-zA-Z\\s]{3,100}$")) {
			return "Invalid Product Name (3-100 characters!)* !";
		}

		if (dto.getDescription() == "") {
			return "Description required* !";
		}

		if (dto.getCategoryid() <= 0) {
			return "Please select category* !";
		}

		if (dto.getSubid() <= 0) {
			return "Please select subcategory* !";
		}
		String price = dto.getPrice();

		if (price == null || price.trim().isEmpty()) {
			return "Price required* !";
		}

		if (!price.matches("^\\d+(\\.\\d{1,2})?$")) {
			return "Only numbers allowed (max 2 decimal)* !";
		}

		double priceValue = Double.parseDouble(price);

		if (priceValue > 5000) {
			return "Price cannot be more than 5000";
		}

		if (dto.getManufacturedate().isEmpty()) {
			return "Manufacture date is required";
		}

		if (!dto.getManufacturedate().matches("^(0[1-9]|[12][0-9]|3[01])/(0[1-9]|1[0-2])/\\d{4}$")) {
			return "Invalid Manufacture Date: Use DD/MM/YYYY";
		}

		if (dto.getProductserialno() == "") {
			return "Product Serial No. cannot be empty* !";
		}

		if (!dto.getProductserialno().matches("^\\d{1,10}$")) {
			return "Only digits allowed (Max 10 digits)* !";
		}

		if (dto.getProductserialno().length() > 10) {
			return "Product Serial Number cannot be more than 10 Digit* !";
		}

		if (dto.getWarrantyandsupport() == "") {
			return " Warranty required* !";
		}

		if (!dto.getWarrantyandsupport().matches("^[a-zA-Z0-9\\s,.-]{5,500}$")) {
			return "Invalid Warranty (5-500 chars, no special symbols)* !";
		}

		if (dto.getImages() == null || dto.getImages().trim().isEmpty()) {
			return "Image required* !";
		}

		if (dto.getPcdid() == null) {
			return "Please select Condition* !";
		}

		if (dto.getProductcolour() == "") {
			return "Please Select ProductColour* !";
		}

		if (dto.getDiscount() == null || dto.getDiscount().isEmpty()) {
			return "Discount is required* !";
		}

		if (!dto.getDiscount().matches("^[0-9]+$")) {
			return "Discount must contain only numbers!";
		}

		try {
			Long discountValue = (long) Integer.parseInt(dto.getDiscount());
			if (discountValue > 100) {
				return "Discount cannot be more than 100%* !";
			}
		} catch (Exception e) {
			return "The discount Number is invalid or too large* !";
		}

		if (dto.getDatefrom() == null) {
			return "Select Valid From Date* !";
		}

		if (!dto.getDatefrom().matches("^\\d{2}/\\d{2}/\\d{4}$")) {
			return "Invalid 'From Date'. Please use DD/MM/YYYY* !";
		}

		if (dto.getDateto() == null) {
			return "Select Valid To Date* !";
		}

		if (!dto.getDateto().matches("^\\d{2}/\\d{2}/\\d{4}$")) {
			return "Invalid 'To Date'. Please use DD/MM/YYYY* !";
		}

		try {
			DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
			LocalDate fromDate = LocalDate.parse(dto.getDatefrom(), dtf);
			LocalDate toDate = LocalDate.parse(dto.getDateto(), dtf);

			if (fromDate.isAfter(toDate)) {
				return "From Date cannot be after To Date* !";
			}

			if (fromDate.isEqual(toDate)) {
				return "From Date and To Date cannot be the same* !";
			}

		} catch (Exception e) {
			return "Invalid Date Format* !";
		}

		try {
			repo.updatesave(dto);
		} catch (Exception e) {
			e.printStackTrace();
			return "Update Database Error ! ";
		}
		return "update";
	}

	public String delete(int id) {
		if (repo.delete(id) > 0) {
			return "delete";
		} else {
			return "DataBase Error* !";
		}

	}
}
