package com.study.ecommerce.services;

import com.study.ecommerce.entities.Cart;
import com.study.ecommerce.entities.CartItem;

public interface CartService {
	
//	to fetch cart of user whose id is provided
  Cart	getCart(String userId);
  
  Cart addToCart(String userId,Integer productId,CartItem cartItem);
  
  void deletCartItem(Integer cartItemId);

}
