package com.example.demo.service;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Optional;

import com.example.demo.beans.UserAddress;
import com.example.demo.dao.UserAddressRepository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;


@Service
public class UserAddressService {

    @Autowired
    private UserAddressRepository userAddressRepository;

    @PersistenceContext
    private EntityManager entityManager;

    public List<UserAddress> getAllUserAddresses() {
        return userAddressRepository.findAll();
    }

    public UserAddress addUserAddress(UserAddress userAddress) {
        return userAddressRepository.save(userAddress);
    }

    @SuppressWarnings("unchecked")
	public List<UserAddress> getUserAddressesByUserId(Integer userid) {
        String sql = "SELECT * FROM User_address WHERE u_id = :userid";
        Query query = entityManager.createNativeQuery(sql, UserAddress.class);
        query.setParameter("userid", userid);
        return query.getResultList();
    }

    public void deleteUserAddress(Integer id) {
        userAddressRepository.deleteById(id);
    }


    
    public UserAddress updateUserAddress(Integer id, UserAddress updatedUserAddress) {
        Optional<UserAddress> optionalUserAddress = userAddressRepository.findById(id);
        if (optionalUserAddress.isPresent()) {
            UserAddress existingUserAddress = optionalUserAddress.get();
            // Update the fields of existingUserAddress with the fields of updatedUserAddress
            existingUserAddress.setName(updatedUserAddress.getName());
            existingUserAddress.setHouseno(updatedUserAddress.getHouseno());
            existingUserAddress.setRoad_colony(updatedUserAddress.getRoad_colony());
            existingUserAddress.setLandmark(updatedUserAddress.getLandmark());
            existingUserAddress.setCity(updatedUserAddress.getCity());
            existingUserAddress.setState(updatedUserAddress.getState());
            existingUserAddress.setZipcode(updatedUserAddress.getZipcode());
            existingUserAddress.setPhnumber(updatedUserAddress.getPhnumber());
            existingUserAddress.setAlternativephnumber(updatedUserAddress.getAlternativephnumber());
            // Save the updated user address
            return userAddressRepository.save(existingUserAddress);
        } else {
            return null; // Return null if the user address with the given id is not found
        }
    }

    public UserAddress getUserAddressById(Integer id) {
        Optional<UserAddress> optionalUserAddress = userAddressRepository.findById(id);
        return optionalUserAddress.orElse(null);
    }
}
