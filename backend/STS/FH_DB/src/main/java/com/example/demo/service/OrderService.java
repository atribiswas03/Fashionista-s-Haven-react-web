package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.beans.Order;
import com.example.demo.dao.OrderRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;

@Service
public class OrderService {
	
	  @Autowired
	    private OrderRepository orderRepository;

	    @PersistenceContext
	    private EntityManager entityManager;

	    
	    public Order addNewOrder(Order order) {
	        return orderRepository.save(order);
	    }

	    @SuppressWarnings("unchecked")
		public List<Order> getOrderByUserId(Integer userid) {
	        String sql = "SELECT * FROM Orders WHERE u_id = :userid";
	        Query query = entityManager.createNativeQuery(sql, Order.class);
	        query.setParameter("userid", userid);
	        return query.getResultList();
	    }
	    
	    public Order getOrderById(Integer id) {
	        Optional<Order> optionalOrder = orderRepository.findById(id);
	        return optionalOrder.orElse(null);
	    }
}
