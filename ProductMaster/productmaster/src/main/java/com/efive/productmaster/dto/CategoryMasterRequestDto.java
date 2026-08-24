package com.efive.productmaster.dto;

import lombok.Data;

@Data
public class CategoryMasterRequestDto
{
   private int categoryid;
   private String active;
   private String categoryname;
   private String categorydescription;

   
}