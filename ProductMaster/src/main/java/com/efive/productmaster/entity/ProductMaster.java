package com.efive.productmaster.entity;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "productmaster")
public class ProductMaster {

	@Id
	private Integer productid;

    private String productname;
    private String description;
    private Double price;
    private String manufacturedate;
    private int productserialno;
    private String warrantyandsupport;
    private String images;
    private int discount;
    private String datefrom;
    private String dateto;
    private String active;
    private int categoryid;
    private int subid;
	private Integer pcdid;
    private List<Integer>productcolourids;
    
    public List<Integer> getProductcolourids() {
		return productcolourids;
	}
	public void setProductcolourids(List<Integer> productcolourids) {
		this.productcolourids = productcolourids;
	}
	public Integer getProductid() {
		return productid;
	}
	public void setProductid(Integer productid) {
		this.productid = productid;
	}
	public String getProductname() {
		return productname;
	}
	public void setProductname(String productname) {
		this.productname = productname;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public Double getPrice() {
		return price;
	}
	public void setPrice(Double price) {
		this.price = price;
	}
	public String getManufacturedate() {
		return manufacturedate;
	}
	public void setManufacturedate(String manufacturedate) {
		this.manufacturedate = manufacturedate;
	}
	public int getProductserialno() {
		return productserialno;
	}
	public void setProductserialno(int productserialno) {
		this.productserialno = productserialno;
	}
	public String getWarrantyandsupport() {
		return warrantyandsupport;
	}
	public void setWarrantyandsupport(String warrantyandsupport) {
		this.warrantyandsupport = warrantyandsupport;
	}
	public String getImages() {
		return images;
	}
	public void setImages(String images) {
		this.images = images;
	}
	public int getDiscount() {
		return discount;
	}
	public void setDiscount(int discount) {
		this.discount = discount;
	}
	public String getDatefrom() {
		return datefrom;
	}
	public void setDatefrom(String datefrom) {
		this.datefrom = datefrom;
	}
	public String getDateto() {
		return dateto;
	}
	public void setDateto(String dateto) {
		this.dateto = dateto;
	}
	public String getActive() {
		return active;
	}
	public void setActive(String active) {
		this.active = active;
	}
	public int getCategoryid() {
		return categoryid;
	}
	public void setCategoryid(int categoryid) {
		this.categoryid = categoryid;
	}
	public int getSubid() {
		return subid;
	}
	public void setSubid(int subid) {
		this.subid = subid;
	}
	public Integer getPcdid() {
		return pcdid;
	}
	public void setPcdid(Integer pcdid) {
		this.pcdid = pcdid;
	} 
    
    
	

}