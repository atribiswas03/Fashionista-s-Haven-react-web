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
@Table(name = "Orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "o_id")
    private Integer id;

    @Column(name = "u_id")
    private Long userid;

    @Column(name = "user_email")
    private String useremail;
    
    
    @Column(name = "p_id")
    private Long p_id;
    
	@Lob
	@Column(name = "product_image", columnDefinition = "LONGBLOB")
	private byte[] product_image;
	
    @Column(name = "product_size")
    private String product_size;

    @Column(name = "product_amount")
    private Long product_amount;

    @Column(name = "product_imagelink")
    private String product_imagelink;

    @Column(name = "product_name")
    private String product_name;

    @Column(name = "product_price")
    private Long product_price;

    @Column(name = "product_category")
    private String product_category;

    @Column(name = "recipient_name")
    private String recipient_name;

    @Column(name = "recipient_phnumber")
    private Long recipient_phnumber;

    @Column(name = "recipient_alternativephnumber")
    private Long recipient_alternativephnumber;

    @Column(name = "recipient_zipcode")
    private Integer recipient_zipcode;

    @Column(name = "recipient_state")
    private String recipient_state;

    @Column(name = "recipient_city")
    private String recipient_city;

    @Column(name = "recipient_houseno")
    private String recipient_houseno;

    @Column(name = "recipient_road_colony")
    private String recipient_road_colony;

    @Column(name = "recipient_landmark")
    private String recipient_landmark;

    @Column(name = "order_time")
    private String order_time;

    @Column(name = "order_date")
    private String order_date;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Long getUserid() {
		return userid;
	}

	public void setUserid(Long userid) {
		this.userid = userid;
	}

	public String getUseremail() {
		return useremail;
	}

	public void setUseremail(String useremail) {
		this.useremail = useremail;
	}

	public Long getP_id() {
		return p_id;
	}

	public void setP_id(Long p_id) {
		this.p_id = p_id;
	}

	public byte[] getProduct_image() {
		return product_image;
	}

	public void setProduct_image(byte[] product_image) {
		this.product_image = product_image;
	}

	public String getProduct_size() {
		return product_size;
	}

	public void setProduct_size(String product_size) {
		this.product_size = product_size;
	}

	public Long getProduct_amount() {
		return product_amount;
	}

	public void setProduct_amount(Long product_amount) {
		this.product_amount = product_amount;
	}

	public String getProduct_imagelink() {
		return product_imagelink;
	}

	public void setProduct_imagelink(String product_imagelink) {
		this.product_imagelink = product_imagelink;
	}

	public String getProduct_name() {
		return product_name;
	}

	public void setProduct_name(String product_name) {
		this.product_name = product_name;
	}

	public Long getProduct_price() {
		return product_price;
	}

	public void setProduct_price(Long product_price) {
		this.product_price = product_price;
	}

	public String getProduct_category() {
		return product_category;
	}

	public void setProduct_category(String product_category) {
		this.product_category = product_category;
	}

	public String getRecipient_name() {
		return recipient_name;
	}

	public void setRecipient_name(String recipient_name) {
		this.recipient_name = recipient_name;
	}

	public Long getRecipient_phnumber() {
		return recipient_phnumber;
	}

	public void setRecipient_phnumber(Long recipient_phnumber) {
		this.recipient_phnumber = recipient_phnumber;
	}

	public Long getRecipient_alternativephnumber() {
		return recipient_alternativephnumber;
	}

	public void setRecipient_alternativephnumber(Long recipient_alternativephnumber) {
		this.recipient_alternativephnumber = recipient_alternativephnumber;
	}

	public Integer getRecipient_zipcode() {
		return recipient_zipcode;
	}

	public void setRecipient_zipcode(Integer recipient_zipcode) {
		this.recipient_zipcode = recipient_zipcode;
	}

	public String getRecipient_state() {
		return recipient_state;
	}

	public void setRecipient_state(String recipient_state) {
		this.recipient_state = recipient_state;
	}

	public String getRecipient_city() {
		return recipient_city;
	}

	public void setRecipient_city(String recipient_city) {
		this.recipient_city = recipient_city;
	}

	public String getRecipient_houseno() {
		return recipient_houseno;
	}

	public void setRecipient_houseno(String recipient_houseno) {
		this.recipient_houseno = recipient_houseno;
	}

	public String getRecipient_road_colony() {
		return recipient_road_colony;
	}

	public void setRecipient_road_colony(String recipient_road_colony) {
		this.recipient_road_colony = recipient_road_colony;
	}

	public String getRecipient_landmark() {
		return recipient_landmark;
	}

	public void setRecipient_landmark(String recipient_landmark) {
		this.recipient_landmark = recipient_landmark;
	}

	public String getOrder_time() {
		return order_time;
	}

	public void setOrder_time(String order_time) {
		this.order_time = order_time;
	}

	public String getOrder_date() {
		return order_date;
	}

	public void setOrder_date(String order_date) {
		this.order_date = order_date;
	}

	public Order() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Order(Integer id, Long userid, String useremail, Long p_id, byte[] product_image, String product_size,
			Long product_amount, String product_imagelink, String product_name, Long product_price,
			String product_category, String recipient_name, Long recipient_phnumber, Long recipient_alternativephnumber,
			Integer recipient_zipcode, String recipient_state, String recipient_city, String recipient_houseno,
			String recipient_road_colony, String recipient_landmark, String order_time, String order_date) {
		super();
		this.id = id;
		this.userid = userid;
		this.useremail = useremail;
		this.p_id = p_id;
		this.product_image = product_image;
		this.product_size = product_size;
		this.product_amount = product_amount;
		this.product_imagelink = product_imagelink;
		this.product_name = product_name;
		this.product_price = product_price;
		this.product_category = product_category;
		this.recipient_name = recipient_name;
		this.recipient_phnumber = recipient_phnumber;
		this.recipient_alternativephnumber = recipient_alternativephnumber;
		this.recipient_zipcode = recipient_zipcode;
		this.recipient_state = recipient_state;
		this.recipient_city = recipient_city;
		this.recipient_houseno = recipient_houseno;
		this.recipient_road_colony = recipient_road_colony;
		this.recipient_landmark = recipient_landmark;
		this.order_time = order_time;
		this.order_date = order_date;
	}

	@Override
	public String toString() {
		return "Order [id=" + id + ", userid=" + userid + ", useremail=" + useremail + ", p_id=" + p_id
				+ ", product_image=" + Arrays.toString(product_image) + ", product_size=" + product_size
				+ ", product_amount=" + product_amount + ", product_imagelink=" + product_imagelink + ", product_name="
				+ product_name + ", product_price=" + product_price + ", product_category=" + product_category
				+ ", recipient_name=" + recipient_name + ", recipient_phnumber=" + recipient_phnumber
				+ ", recipient_alternativephnumber=" + recipient_alternativephnumber + ", recipient_zipcode="
				+ recipient_zipcode + ", recipient_state=" + recipient_state + ", recipient_city=" + recipient_city
				+ ", recipient_houseno=" + recipient_houseno + ", recipient_road_colony=" + recipient_road_colony
				+ ", recipient_landmark=" + recipient_landmark + ", order_time=" + order_time + ", order_date="
				+ order_date + "]";
	}

	

    
}
