package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


import com.example.demo.entity.Product;
import com.example.demo.service.ProductDAO;

import io.swagger.v3.oas.annotations.parameters.RequestBody;

@RestController
public class ProductController {
@Autowired
ProductDAO dao;

@PostMapping("/add")
public Product saveproduct(@RequestBody Product p) {
	return dao.saveAllProduct(p);
}

@GetMapping("/show")
public List<Product>getByNP(@RequestParam String name, @RequestParam double price) {
	return dao.getByNameAndPrice(name,price);

}


}
