package com.study.ecommerce.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import com.study.ecommerce.entities.Product;

@RepositoryRestResource(path = "product")
public interface ProductRepository extends JpaRepository<Product, Integer>{

	List<Product> findByName(String name);
	List<Product> findByNameStartingWith(String name);
	
	List<Product> findByPriceLessThan(Integer price);
	
	List<Product> findByPriceBetween(Integer startprice, Integer endprice);
	//http://localhost:8080/product/search/findByPriceBetween?startprice=500&endprice=2000
	
	//more such methods like - less than equal, between etc
	//https://docs.spring.io/spring-data/jpa/reference/jpa/query-methods.html
	
}
