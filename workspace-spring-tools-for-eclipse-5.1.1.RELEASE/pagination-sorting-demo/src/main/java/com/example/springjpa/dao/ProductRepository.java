

package com.example.springjpa.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.springjpa.entity.Product;
 
public interface ProductRepository extends JpaRepository<Product,Integer>{
 
}
