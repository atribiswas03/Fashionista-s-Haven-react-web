package com.example.demo.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.demo.beans.Cart;
import com.example.demo.service.CartService;

@RestController
@RequestMapping("/cart")
@CrossOrigin(origins = "http://localhost:3000")
public class CartController {

    @Autowired
    CartService cartService;

    @GetMapping(value = "/getall")
    public List<Cart> getAllCartData() {
        return cartService.getAllCartData();
    }

    @PostMapping(value = "/adddata")
    public Cart addCartData(@RequestBody Cart cart) {
        return cartService.addCartData(cart);
    }

    @GetMapping(value = "/getcartbyuserid/{id}")
    public List<Cart> getUserAddressesByUserId(@PathVariable("id") Integer userid) {
        return cartService.getCartItemsByUserId(userid);
    }

    @DeleteMapping("/deleteCart/{id}")
    public void deleteUserAddress(@PathVariable("id") Integer id) {
    	cartService.deleteCartItem(id);
    }
   
    @GetMapping("/getcartbyid/{id}")
    public ResponseEntity<Cart> getCartById(@PathVariable("id") Integer id) {
        Cart cart = cartService.getCartById(id);
        if (cart != null) {
            return ResponseEntity.ok(cart);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    
}
