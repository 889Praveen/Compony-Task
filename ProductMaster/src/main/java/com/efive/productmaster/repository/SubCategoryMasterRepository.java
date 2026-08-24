package com.efive.productmaster.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.efive.productmaster.entity.SubCategoryMaster;

public interface SubCategoryMasterRepository extends JpaRepository<SubCategoryMaster, Integer> {
	
	

  List<SubCategoryMaster> findAll();

boolean existsBySubcategoryname(String subcategoryname);

boolean existsBySubcategorynameIgnoreCaseAndCategory_Id(String subcategoryname, int categoryid);

boolean existsBySubcategorynameIgnoreCaseAndCategory_IdAndSubcategoryidNot(String trim, int categoryid,
		int subcategoryid);








}