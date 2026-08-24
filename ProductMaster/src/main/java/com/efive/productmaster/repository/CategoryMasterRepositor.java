package com.efive.productmaster.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.efive.productmaster.entity.CategoryMaster;


public interface CategoryMasterRepositor extends JpaRepository<CategoryMaster, Integer>
{
 
//	Optional<CategoryMaster> findByCategoryname(String categoryname);

	boolean existsByCategoryname(String categoryname);
	
	List<CategoryMaster> findAll();

	boolean existsByActive(String active);


}