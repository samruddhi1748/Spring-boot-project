package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.entity.Product;
import com.example.demo.repository.ProductJPA;

import io.swagger.v3.oas.annotations.parameters.RequestBody;

					
public class ProductDAO {
	@Autowired
	ProductJPA jpa;
	
	public Product saveAllProduct(@RequestBody Product p) {
		return jpa.save(p);
	}
	
	public List<Product> getByNameAndPrice(@RequestParam String name, @RequestParam double price) {
		return jpa.findByNamePrice(name, price);

	}
	

}
