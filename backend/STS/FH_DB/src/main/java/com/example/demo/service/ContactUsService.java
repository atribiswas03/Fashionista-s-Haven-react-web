package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.beans.ContactUs;
import com.example.demo.dao.ContactUsRepository;

@Service
public class ContactUsService {
	 @Autowired
	    ContactUsRepository contactUsRepository;

	    public List<ContactUs> getAllContactUs() {
	        return contactUsRepository.findAll();
	    }

	    public ContactUs addContactUs(ContactUs contactus) {
	        return contactUsRepository.save(contactus);
	    }
	    public void deleteContactUs(Integer id) 
		 {
	    	contactUsRepository.deleteById(id);
		 }

}
