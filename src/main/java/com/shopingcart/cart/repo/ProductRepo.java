package com.shopingcart.cart.repo;

import com.shopingcart.cart.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepo extends JpaRepository<Product, Integer> {
    // original Spring Data derived query
    List<Product> findByNameContainingIgnoreCaseOrBrandContainingIgnoreCaseOrDescContainingIgnoreCase(
            String name, String brand, String desc
    );

    // custom wrapper method for cleaner call
    default List<Product> searchProducts(String keyword) {
        return findByNameContainingIgnoreCaseOrBrandContainingIgnoreCaseOrDescContainingIgnoreCase(
                keyword, keyword, keyword
        );
}
}
