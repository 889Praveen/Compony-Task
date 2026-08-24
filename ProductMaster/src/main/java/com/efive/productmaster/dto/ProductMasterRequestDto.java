package com.efive.productmaster.dto;

import lombok.Data;

@Data
public class ProductMasterRequestDto {


	    private int productid;
	    
	    private String productname;
	    private String description;

	    private Integer categoryid;
	    private String categoryname;

	    private int subid;
	    private String subcategoryname;

	    private String price;
	    private String manufacturedate;
	    private String productserialno; 

	    private String warrantyandsupport;
	    private String images;

	    private String discount;
	    private String datefrom;
	    private String dateto;

	    private String active;

	    private Integer pcdid;
	    private String productcondition;
        private String productcolour;
	  
        private String productcolourids;
}