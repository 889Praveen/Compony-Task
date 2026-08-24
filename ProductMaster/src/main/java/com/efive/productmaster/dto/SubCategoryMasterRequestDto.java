package com.efive.productmaster.dto;

import lombok.Data;

@Data
public class SubCategoryMasterRequestDto
{
    int subcategoryid;
   	int categoryid ;
	String active;
	String categoryname;
	String subcategoryname;
	String description;
}