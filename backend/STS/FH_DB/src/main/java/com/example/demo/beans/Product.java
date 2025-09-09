package com.example.demo.beans;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;

import java.lang.Boolean;
import java.util.Arrays;


@Entity
@Table(name = "Product")
public class Product {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="p_id")
	private Integer id;
	
	@Column(name="p_name")
	private String name;
	
	@Column(name="p_brand")
	private String brand;

	@Column(name="p_price")
	private Integer price;
	
	@Column(name="p_description")
	private String description;
	
	@Column(name="p_category")
	private String category;
	
	@Column(name="p_stock")
	private Integer stock;
	
	@Column(name="p_reviews")
	private Integer reviews;
	
	@Column(name="p_stars")
	private Float stars;
	
    @Lob
    @Column(name = "p_image", columnDefinition = "LONGBLOB")
    private byte[] image;

    
	@Column(name="p_imagelink")
	private String imagelink;
	
	@Column(name="p_featured")
	private Boolean featured;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getBrand() {
		return brand;
	}

	public void setBrand(String brand) {
		this.brand = brand;
	}

	public Integer getPrice() {
		return price;
	}

	public void setPrice(Integer price) {
		this.price = price;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public Integer getStock() {
		return stock;
	}

	public void setStock(Integer stock) {
		this.stock = stock;
	}

	public Integer getReviews() {
		return reviews;
	}

	public void setReviews(Integer reviews) {
		this.reviews = reviews;
	}

	public Float getStars() {
		return stars;
	}

	public void setStars(Float stars) {
		this.stars = stars;
	}

	public byte[] getImage() {
		return image;
	}

	public void setImage(byte[] image) {
		this.image = image;
	}

	public String getImagelink() {
		return imagelink;
	}

	public void setImagelink(String imagelink) {
		this.imagelink = imagelink;
	}

	public Boolean getFeatured() {
		return featured;
	}

	public void setFeatured(Boolean featured) {
		this.featured = featured;
	}

	
	public Product() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Product(Integer id, String name, String brand, Integer price, String description, String category,
			Integer stock, Integer reviews, Float stars, byte[] image, String imagelink, Boolean featured) {
		super();
		this.id = id;
		this.name = name;
		this.brand = brand;
		this.price = price;
		this.description = description;
		this.category = category;
		this.stock = stock;
		this.reviews = reviews;
		this.stars = stars;
		this.image = image;
		this.imagelink = imagelink;
		this.featured = featured;
	}

	@Override
	public String toString() {
		return "Product [id=" + id + ", name=" + name + ", brand=" + brand + ", price=" + price + ", description="
				+ description + ", category=" + category + ", stock=" + stock + ", reviews=" + reviews + ", stars="
				+ stars + ", image=" + Arrays.toString(image) + ", imagelink=" + imagelink + ", featured=" + featured
				+ "]";
	}


	
	


}
