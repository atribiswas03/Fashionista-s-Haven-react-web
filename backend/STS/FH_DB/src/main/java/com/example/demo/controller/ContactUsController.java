package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.beans.ContactUs;
import com.example.demo.service.ContactUsService;

@RestController
@RequestMapping("/contactus")
@CrossOrigin(origins = "http://localhost:3000")
public class ContactUsController {
	@Autowired
	ContactUsService contactUsService;

    @GetMapping("/getallcontactus")
    public List<ContactUs> getAllContactUs() {
        return contactUsService.getAllContactUs();
    }


    @PostMapping("/addcontactus")
    public ContactUs addContactUs(@RequestBody ContactUs contactus) {
        return contactUsService.addContactUs(contactus);
    }
    
    @DeleteMapping("/deletecontactus/{id}")
    public void deleteContactUs(@PathVariable("id") Integer id) {
    	contactUsService.deleteContactUs(id);
    }
}
