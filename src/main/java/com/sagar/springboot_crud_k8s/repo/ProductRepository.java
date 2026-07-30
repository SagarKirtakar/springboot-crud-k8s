package com.sagar.springboot_crud_k8s.repo;


import com.sagar.springboot_crud_k8s.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {

}