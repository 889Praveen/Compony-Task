package com.efive.productmaster.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.efive.productmaster.entity.ProductCondition;
@Repository
public interface ProductConditionRepository extends JpaRepository<ProductCondition , Integer>{
	
}