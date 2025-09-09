package com.example.demo.beans;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "User_address")
public class UserAddress {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="ua_id")
	private Integer id;
	
	@Column(name="u_id")
	private Integer userid;
	
	@Column(name="ua_name")
	private String name;
	
	@Column(name="ua_phnumber")
	private Long phnumber;
	
	@Column(name="ua_alternativephnumber")
	private Long alternativephnumber;
	
	@Column(name="ua_zipcode")
	private Integer zipcode;
	
	@Column(name="ua_state")
	private String state;
	
	
	@Column(name="ua_city")
	private String city;
	
	@Column(name="ua_houseno")
	private String houseno;
	
	@Column(name="ua_road_colony")
	private String road_colony;
	
	@Column(name="ua_landmark")
	private String landmark;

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

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Long getPhnumber() {
		return phnumber;
	}

	public void setPhnumber(Long phnumber) {
		this.phnumber = phnumber;
	}

	public Long getAlternativephnumber() {
		return alternativephnumber;
	}

	public void setAlternativephnumber(Long alternativephnumber) {
		this.alternativephnumber = alternativephnumber;
	}

	public Integer getZipcode() {
		return zipcode;
	}

	public void setZipcode(Integer zipcode) {
		this.zipcode = zipcode;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getHouseno() {
		return houseno;
	}

	public void setHouseno(String houseno) {
		this.houseno = houseno;
	}

	public String getRoad_colony() {
		return road_colony;
	}

	public void setRoad_colony(String road_colony) {
		this.road_colony = road_colony;
	}

	public String getLandmark() {
		return landmark;
	}

	public void setLandmark(String landmark) {
		this.landmark = landmark;
	}
	
	

	public UserAddress() {
		super();
		// TODO Auto-generated constructor stub
	}

	public UserAddress(Integer id, Integer userid, String name, Long phnumber, Long alternativephnumber,
			Integer zipcode, String state, String city, String houseno, String road_colony, String landmark) {
		super();
		this.id = id;
		this.userid = userid;
		this.name = name;
		this.phnumber = phnumber;
		this.alternativephnumber = alternativephnumber;
		this.zipcode = zipcode;
		this.state = state;
		this.city = city;
		this.houseno = houseno;
		this.road_colony = road_colony;
		this.landmark = landmark;
	}

	@Override
	public String toString() {
		return "UserAddress [id=" + id + ", userid=" + userid + ", name=" + name + ", phnumber=" + phnumber
				+ ", alternativephnumber=" + alternativephnumber + ", zipcode=" + zipcode + ", state=" + state
				+ ", city=" + city + ", houseno=" + houseno + ", road_colony=" + road_colony + ", landmark=" + landmark
				+ "]";
	}
	
	
	
}
