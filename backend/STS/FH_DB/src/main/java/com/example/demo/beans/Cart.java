package com.example.demo.beans;

import java.util.Arrays;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;

@Entity
@Table(name = "Cart")
public class Cart {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="c_id")
	private Integer id;
	
	@Column(name="u_id")
	private Integer userid;
	
	
	@Column(name="p_id")
	private Integer p_id;
	
	
	@Column(name="c_size")
	private String size;
	
	
	@Column(name="c_amount")
	private Integer amount;


	@Lob
	@Column(name = "c_image", columnDefinition = "LONGBLOB")
	private byte[] image;
	 
	@Column(name="c_imagelink")
	private String imagelink;
	
	
	@Column(name="c_name")
	private String name;
	
	
	@Column(name="c_price")
	private Long price;

	@Column(name="c_category")
	private String category;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Integer getUserid() {
		return userid;
	}

	public void setUserid(Integer userid) {
		this.userid = userid;
	}

	public Integer getP_id() {
		return p_id;
	}

	public void setP_id(Integer p_id) {
		this.p_id = p_id;
	}

	public String getSize() {
		return size;
	}

	public void setSize(String size) {
		this.size = size;
	}

	public Integer getAmount() {
		return amount;
	}

	public void setAmount(Integer amount) {
		this.amount = amount;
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

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Long getPrice() {
		return price;
	}

	public void setPrice(Long price) {
		this.price = price;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	
	public Cart() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Cart(Integer id, Integer userid, Integer p_id, String size, Integer amount, byte[] image, String imagelink,
			String name, Long price, String category) {
		super();
		this.id = id;
		this.userid = userid;
		this.p_id = p_id;
		this.size = size;
		this.amount = amount;
		this.image = image;
		this.imagelink = imagelink;
		this.name = name;
		this.price = price;
		this.category = category;
	}

	@Override
	public String toString() {
		return "Cart [id=" + id + ", userid=" + userid + ", p_id=" + p_id + ", size=" + size + ", amount=" + amount
				+ ", image=" + Arrays.toString(image) + ", imagelink=" + imagelink + ", name=" + name + ", price="
				+ price + ", category=" + category + "]";
	}

	
	
	
	
}