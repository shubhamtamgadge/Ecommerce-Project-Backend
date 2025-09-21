package com.shubham.ecommerce.repo;

import com.shubham.ecommerce.entity.Product;
import com.shubham.ecommerce.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product,Long> {


}
