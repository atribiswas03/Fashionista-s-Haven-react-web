package com.example.demo.controller;

import java.sql.Date;
import java.text.SimpleDateFormat;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.beans.Order;
import com.example.demo.service.OrderService;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;

@RestController
@RequestMapping("/order")
@CrossOrigin(origins = "http://localhost:3000")
public class OrderController {

	@Autowired
    private OrderService orderService;

    @Autowired
    JavaMailSender emailSender;

    private String getCurrentDate() {
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Date date = new Date(System.currentTimeMillis());
        return formatter.format(date);
    }
    
    @PostMapping(value = "/addNewOrder")
    public Order addNewOrder(@RequestBody Order order) throws MessagingException {
        // Add the order to the database
        Order addedOrder = orderService.addNewOrder(order);

        // Send an email with order details
        sendOrderDetails(addedOrder);

        return addedOrder;
    }

    public void sendOrderDetails(Order order) throws MessagingException {
        MimeMessage message = emailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, true);
        
        try {
            helper.setTo(order.getUseremail());
            helper.setSubject("Your Order Is Confirmed !!");

         // Determine if the Size column should be included
            String sizeColumn = "";
            if (!order.getProduct_category().equals("accessories") && !order.getProduct_category().equals("saree") && !order.getProduct_category().equals("kid's wear")) {
                sizeColumn = "<th>Size</th>";
            }

            // Calculate discount percentage
            double totalAmount = (order.getProduct_price() / order.getProduct_amount()) * order.getProduct_amount(); // Total amount without discount
            double discountedAmount = totalAmount + 250000; // Total amount with discount
            double discount = (discountedAmount - totalAmount) / discountedAmount * 100; // Discount percentage
            double discountPercentage = Math.floor(discount);

            
            double productPrice = order.getProduct_price() / 100.0; // Assuming the price is in cents, convert it to a decimal value
            String formattedPrice = String.format("%.2f", productPrice);
            
            double productMRP = ((order.getProduct_price() / order.getProduct_amount()) + 250000)/100.0; // Assuming the price is in cents, convert it to a decimal value
            String formattedMRP = String.format("%.2f", productMRP);
            
            
            // Construct the HTML content
            String htmlContent = "<html><body>" +
                                "<h2>Order Details</h2>" +
                                "<table border=\"1\">" +
                                "<tr><td colspan=\"3\"><b>Order Id:</b> OD" + order.getId() + "</td><td><b>Order Date:</b> " + order.getOrder_date() + "</td></tr>" +
                                "<tr><td colspan=\"3\"><b>Invoice Date:</b> " + getCurrentDate() + "</td><td style=\"border-right:none\"><b>GSTIN:</b> 09AGLPT0535C1ZF<br/><b>PAN:</b> SFFADFADA</td></tr>" +
                                "<tr style=\"border:none\"><td colspan=\"3\"><b>Sold By:</b><br/>Fashionista's Haven Retail Private Limited<br/>27, Karl Marx Sarani Rd,<br/>Khidirpur, Kolkata,<br/>West Bengal 700023</td>" +
                                "<td colspan=\"3\"><b>Shipping Address:</b><br/>" + order.getRecipient_name() + "<br/>" + order.getRecipient_houseno() + ", " + order.getRecipient_road_colony() + ",<br/>" + order.getRecipient_landmark() + "<br/>" + order.getRecipient_city() + ", " + order.getRecipient_state() + ",<br/>" + order.getRecipient_zipcode() + "<br/>Phone Number: " + order.getRecipient_phnumber() + (order.getRecipient_alternativephnumber() != null ? ", " + order.getRecipient_alternativephnumber() : "") + "</td>" +
                                "<td colspan=\"3\"><b>Billing Address:</b><br/>" + order.getRecipient_name() + "<br/>" + order.getRecipient_houseno() + ", " + order.getRecipient_road_colony() + ",<br/>" + order.getRecipient_landmark() + "<br/>" + order.getRecipient_city() + ", " + order.getRecipient_state() + ",<br/>" + order.getRecipient_zipcode() + "<br/>Phone Number: " + order.getRecipient_phnumber() + (order.getRecipient_alternativephnumber() != null ? ", " + order.getRecipient_alternativephnumber() : "") + "</td>" +
                                "<td style=\"border:none\"><div style=\"text-align:center\"><img width=\"150px\" height=\"150px\" style=\"margin-bottom:-20px\" src=\"https://drive.google.com/uc?export=download&id=1K3EiJtzPUfBMQk56_2dYFImhHJMa_FAM\" alt=\"QR Code\" /></div></td></tr>" +
                                "<tr><th>Product Details</th><th>Qty</th>" + sizeColumn + "<th>MRP</th><th>Discount</th><th style=\"border-right:none\">Total (Including Tax)</th></tr>" +
                                "<tr><td><img src='" + order.getProduct_imagelink() + "' style=\"width:100px;height:150px\" /><p style=\"font-size:12px\">" + order.getProduct_name() + "</p></td>" +
                                "<td>" + order.getProduct_amount() + "</td>" +
                                (sizeColumn.equals("") ? "" : "<td>" + order.getProduct_size() + "</td>") +
                                "<td> &#8377;" + formattedMRP + "</td>" +
                                "<td>" + discountPercentage + "%</td>" +
                                "<td> &#8377;" + formattedPrice + "</td></tr>" +
                                "<tr><td colspan=\"" + (sizeColumn.equals("") ? "2" : "3") + "\">Shipping & Handling Charges</td><td>&#8377;500.00</td><td>100%</td><td>&#8377;0.00</td></tr>" +
                                "<tr><td colspan=\"6\" class=\"tot\" style=\"text-align: right; color: green; font-weight: 800;\"><p>Total Price : <span>&#8377;" + ((order.getProduct_price())/100) + "</span></p></td></tr>" +
                                "</table>" +
                                 "<p><br/><br/><br/><br/><br/>Best Regards,</p>"
                                + "<p>Team FASHIONISTA'S HAVEN</p>"
                                + "<img width='90' height='40' src=\"https://drive.google.com/uc?export=download&id=1wdLJf1J3yIyNC_TXfMPHq4EkIuR-AljL\" />" +
                                "</body></html>";





            helper.setText(htmlContent, true);
            emailSender.send(message);
        } catch (MessagingException e) {
            e.printStackTrace();
            // Handle email sending failure
        }
    }


    @GetMapping(value = "/getorderbyuserid/{id}")
    public List<Order> getOrderByUserId(@PathVariable("id") Integer userid) {
        return orderService.getOrderByUserId(userid);
    }
    
    
    @GetMapping("/getorderbyid/{id}")
    public ResponseEntity<Order> getOrderById(@PathVariable("id") Integer id) {
    	Order order = orderService.getOrderById(id);
        if (order != null) {
            return ResponseEntity.ok(order);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
