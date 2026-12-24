package com.myimdb.searchbook.repo;


import com.myimdb.searchbook.model.Product;
import org.springframework.data.domain.Example;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Long> {
    Optional<Product> findById(Long id);

    Optional<Product> findByNameIgnoreCase(String name);

    Optional<List<Product>> findByNameContaining(String name);

    Optional<List<Product>> findByNameStartingWithAndPriceGreaterThan(String name, double price);

//    @Query("")
//    Optional<List<Product>> findByQuery();

    Product save(Product product);



}
