// User.java
package com.example.demo.beans;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;

@Entity
@Table(name = "Users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "u_id")
    private Integer id;

    @Column(name = "u_name")
    private String name;

    @Lob
    @Column(name = "u_photo", columnDefinition = "LONGBLOB")
    private byte[] photo;

    @Column(name = "u_email")
    private String email;

    @Column(name = "u_phonenumber")
    private Long phoneNumber;

    @Column(name = "u_password")
    private String password;
    
    

    // Getters and setters, constructors, toString methods
    // Constructor methods
    public User() {
    }

    public User(String name, byte[] photo, String email, Long phoneNumber, String password) {
        this.name = name;
        this.photo = photo;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.password = password;
    }

    // Getter and Setter methods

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

    public byte[] getPhoto() {
        return photo;
    }

    public void setPhoto(byte[] photo) {
        this.photo = photo;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Long getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(Long phnumber) {
        this.phoneNumber = phnumber;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    // toString method
    @Override
    public String toString() {
        return "User [id=" + id + ", name=" + name + ", photo=" + photo + ", email=" + email + ", phoneNumber="
                + phoneNumber + ", password=" + password + "]";
    }

}
