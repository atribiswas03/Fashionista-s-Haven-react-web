package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.beans.Cart;
import com.example.demo.dao.CartRepository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;


@Service
public class CartService {

    @Autowired
    CartRepository cartRepository;

    @PersistenceContext
    private EntityManager entityManager;
    
    public List<Cart> getAllCartData() {
        return cartRepository.findAll();
    }

    public Cart addCartData(Cart cart) {
        return cartRepository.save(cart);
    }

   
    @SuppressWarnings("unchecked")
  	public List<Cart> getCartItemsByUserId(Integer userid) {
          String sql = "SELECT * FROM Cart WHERE u_id = :userid";
          Query query = entityManager.createNativeQuery(sql, Cart.class);
          query.setParameter("userid", userid);
          return query.getResultList();
      }
 

    
    public void deleteCartItem(Integer id) {
        cartRepository.deleteById(id);
    }

    public Cart getCartById(Integer id) {
        Optional<Cart> optionalCart = cartRepository.findById(id);
        return optionalCart.orElse(null);
    }
    
   
}