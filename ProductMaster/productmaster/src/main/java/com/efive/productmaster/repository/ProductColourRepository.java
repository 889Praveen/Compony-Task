package com.efive.productmaster.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.efive.productmaster.entity.ProductColour;
@Repository
public interface ProductColourRepository extends JpaRepository<ProductColour, Integer>{
	
}