package com.example.demo.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;


import com.example.demo.entity.Product;
@Repository
public interface ProductJPA extends JpaRepository<Product,Integer> {
	
	  @Query("select p from Product p where p.name=?1 and p.price=?2")
	  public List<Product> findByNamePrice(String name, double price);
     
      public List<Product>findAll();
   @Query("select p from Product p where p.id=?1")
   public Optional<Product>findById(int id);
}
