package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.demo.beans.Feedback;
import com.example.demo.service.FeedbackService;

@RestController
@RequestMapping("/feedbacks")
@CrossOrigin(origins = "http://localhost:3000")
public class FeedbackController {

    @Autowired
    FeedbackService feedbackService;

    @GetMapping("/getallfeedbacks")
    public List<Feedback> getAllFeedbacks() {
        return feedbackService.getAllFeedbacks();
    }

    @GetMapping("/getfeedback/{id}")
    public Feedback getFeedback(@PathVariable("id") Integer id) {
        return feedbackService.getFeedback(id);
    }
    
    @PostMapping(value="/addfeedback")
    public Feedback addFeedback(@RequestBody Feedback feedback)
	{
		return feedbackService.addFeedback(feedback);
	}
    
//    @PostMapping("/addfeedback")
//    public ResponseEntity<Feedback> addFeedback(@RequestBody Feedback feedback) {
//        Feedback savedFeedback = feedbackService.addFeedback(feedback);
//        return new ResponseEntity<>(savedFeedback, HttpStatus.CREATED);
//    }

}

