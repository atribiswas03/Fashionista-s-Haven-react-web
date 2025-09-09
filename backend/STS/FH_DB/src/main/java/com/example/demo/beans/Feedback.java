package com.example.demo.beans;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "Feedbacks")
public class Feedback {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "f_id")
    private Integer id;
    
    @Column(name = "u_id")
    private Integer userId;
    
    @Column(name = "f_description")
    private String message;

    @Column(name = "f_star")
    private Integer rating;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Integer getUserid() {
		return userId;
	}

	public void setUserid(Integer userid) {
		this.userId = userid;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public Integer getRating() {
		return rating;
	}

	public void setRating(Integer rating) {
		this.rating = rating;
	}
	
	

	public Feedback() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Feedback(Integer id, Integer userId, String message, Integer rating) {
		super();
		this.id = id;
		this.userId = userId;
		this.message = message;
		this.rating = rating;
	}

	@Override
	public String toString() {
		return "Feedback [id=" + id + ", userId=" + userId + ", message=" + message + ", rating=" + rating + "]";
	}
    
	
    
}

