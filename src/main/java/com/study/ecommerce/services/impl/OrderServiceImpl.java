package com.study.ecommerce.services.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.study.ecommerce.entities.Address;
import com.study.ecommerce.entities.Cart;
import com.study.ecommerce.entities.CartItem;
import com.study.ecommerce.entities.Order;
import com.study.ecommerce.entities.OrderItem;
import com.study.ecommerce.entities.User;
import com.study.ecommerce.repositories.AddressRepository;
import com.study.ecommerce.repositories.CartItemRepository;
import com.study.ecommerce.repositories.OrderItemRepository;
import com.study.ecommerce.repositories.OrderRepository;
import com.study.ecommerce.repositories.UserRepository;
import com.study.ecommerce.services.OrderService;

@Service
public class OrderServiceImpl implements OrderService {
	
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private AddressRepository addressRepository;
	
	@Autowired
	private OrderRepository orderRepository;
	
	@Autowired
	private OrderItemRepository orderItemRepository;
	
	@Autowired
	private CartItemRepository cartItemRepository;


	@Override
	public Order createOrder(String userId, Integer addressId) {
		 // 1. Fetch User
	    User user = userRepository.findById(userId)
	            .orElseThrow(() -> new RuntimeException("User not found"));
	    // 2. Fetch Address
	    Address address = addressRepository.findById(addressId)
	            .orElseThrow(() -> new RuntimeException("Address not found"));
	    // 3. Fetch Cart
	    Cart cart = user.getCart();
	    // 4. Calculate total amount
	    double total = 0;
	    for (CartItem item : cart.getCartItems()) {
	        total += item.getProduct().getPrice() * item.getQuantity();
	    }
	    // 5. Create Order
	    Order order = new Order();
	    order.setUser(user);
	    order.setAddress(address);
	    order.setStatus("PLACED");
	    order.setPaymentStatus("SUCCESS");
	
	    orderRepository.save(order);
	    // 6. Create OrderItems
	    for (CartItem item : cart.getCartItems()) {
	        OrderItem orderItem = new OrderItem();
	        orderItem.setOrder(order);
	        orderItem.setProduct(item.getProduct());
	        orderItem.setQuantity(item.getQuantity());
	        orderItemRepository.save(orderItem);
	    }
	    // 7. Clear Cart
	    cartItemRepository.deleteAll(cart.getCartItems());
	    return order;
	}

	@Override
	public List<Order> getOrders(String userId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Order getOrder(Integer orderId) {
		// TODO Auto-generated method stub
		return null;
	}

}
