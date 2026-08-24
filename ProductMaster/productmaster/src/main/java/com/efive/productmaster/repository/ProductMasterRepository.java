package com.efive.productmaster.repository;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.efive.productmaster.dto.ProductMasterRequestDto;

@Repository
public class ProductMasterRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public int Insertsave(ProductMasterRequestDto product) { 
        
     //   String colourIdsString = (product.getProductcolourids() != null && !product.getProductcolourids().isEmpty())? product.getProductcolourids().stream().map(String::valueOf).collect(java.util.stream.Collectors.joining(",")) : null;

    
        String sql = "INSERT INTO productmaster " +
                "(productname, description, price, manufacturedate, productserialno, " +
                "warrantyandsupport, images, discount, datefrom, dateto, active, categoryid, subid, pcdid, pcolourid) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";


        return jdbcTemplate.update(sql,
                product.getProductname(),
                product.getDescription(),
                product.getPrice(),
                product.getManufacturedate(),
                product.getProductserialno(),
                product.getWarrantyandsupport(),
                product.getImages(),
                product.getDiscount(),
                product.getDatefrom(),
                product.getDateto(),
                product.getActive(),
                product.getCategoryid(),
                product.getSubid(),
                product.getPcdid(),
                product.getProductcolourids()
               
        );
    }
    
    public int Unicaproduct(ProductMasterRequestDto dto)
    {
    	String sql="select * from productmaster where productname=?";
    	return jdbcTemplate.update(sql,dto.getProductname());
    }
   
    
    public List<Map<String, Object>> Display() {
        String sql = "SELECT pm.productid, pm.productname, pm.description, " +
                     "pm.price, pm.discount, pm.active, pm.images, " +
                     "pm.manufacturedate, pm.warrantyandsupport, pm.productserialno, " +
                     "pm.datefrom, pm.dateto,pm.categoryid, pm.subid,  " +
                     "cm.categoryname AS category, " +
                     "sc.subcategoryname AS subcategory, " +
                     "pc.productcondition AS productcondition,pm.pcolourid  " +
                     "FROM productmaster pm " +
                     "LEFT JOIN categorymaster cm ON pm.categoryid = cm.id " +
                     "LEFT JOIN subcategorymaster sc ON pm.subid = sc.subcategoryid " +
                     "LEFT JOIN productcondition pc ON pm.pcdid = pc.pcdid";
        
        return jdbcTemplate.queryForList(sql);
    }



    public int updatesave(ProductMasterRequestDto dto) {

        String sql = "UPDATE productmaster SET " +
                "productname = ?, " +
                "description = ?, " +
                "categoryid = ?, " +
                "subid = ?, " +
                "price = ?, " +
                "manufacturedate = ?, " +
                "productserialno = ?, " +
                "warrantyandsupport = ?, " +
                "pcdid = ?, " +
                "pcolourid = ?, " +
                "discount = ?, " +
                "datefrom = ?, " +
                "dateto = ?, " +
                "active = ?, " +
                "images = ? " +
                "WHERE productid = ?";

      return jdbcTemplate.update(sql,
                dto.getProductname(),
                dto.getDescription(),
                dto.getCategoryid(),
                dto.getSubid(),
                dto.getPrice(),
                dto.getManufacturedate(),
                dto.getProductserialno(),
                dto.getWarrantyandsupport(),
                dto.getPcdid(),
                dto.getProductcolourids(),  
                dto.getDiscount(),
                dto.getDatefrom(),
                dto.getDateto(),
                dto.getActive(),
                dto.getImages(),
                dto.getProductid()
        );
    }




	public int delete(int id) {
    
		String sql="Delete from productmaster where productid=?";
		
		return jdbcTemplate.update(sql,id);
		
	}
    
}




