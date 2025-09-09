package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.beans.UserAddress;
import com.example.demo.service.UserAddressService;

import java.util.List;

@RestController
@RequestMapping("/useraddress")
@CrossOrigin(origins = "http://localhost:3000")
public class UserAddressController {

    @Autowired
    private UserAddressService userAddressService;

    @GetMapping(value = "/getall")
    public List<UserAddress> getAllUserAddress() {
        return userAddressService.getAllUserAddresses();
    }

    @GetMapping(value = "/getaddressesbyuserid/{id}")
    public List<UserAddress> getUserAddressesByUserId(@PathVariable("id") Integer userid) {
        return userAddressService.getUserAddressesByUserId(userid);
    }

    @GetMapping("/getaddressbyid/{id}")
    public ResponseEntity<UserAddress> getUserAddressById(@PathVariable("id") Integer id) {
        UserAddress userAddress = userAddressService.getUserAddressById(id);
        if (userAddress != null) {
            return ResponseEntity.ok(userAddress);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping(value = "/addaddress")
    public UserAddress addUserAddress(@RequestBody UserAddress useraddress) {
        return userAddressService.addUserAddress(useraddress);
    }

    @PutMapping(value = "/updateaddress/{id}")
    public UserAddress updateUserAddress(@PathVariable("id") Integer id, @RequestBody UserAddress useraddress) {
        return userAddressService.updateUserAddress(id, useraddress);
    }

    @DeleteMapping("/deleteAddress/{id}")
    public void deleteUserAddress(@PathVariable("id") Integer id) {
        userAddressService.deleteUserAddress(id);
    }
}
