package com.myimdb.searchbook.controller;

import com.myimdb.searchbook.model.Product;
import com.myimdb.searchbook.model.ProductCategory;
import com.myimdb.searchbook.repo.CategoryRepository;
import com.myimdb.searchbook.repo.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@RestController
public class ProductController {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    @GetMapping("/findByProductId/{id}")
    public Product findByProductId(@PathVariable Long id) {
        Optional<Product> ans = productRepository.findById(id);
        return ans.orElse(null);
    }

    @GetMapping("/findByProductTitle/{title}")
    public Product findByProductId(@PathVariable String title) {
        Optional<Product> ans = productRepository.findByNameIgnoreCase(title);
        return ans.orElse(null);
    }

    @GetMapping("/findByPart/{title}")
    public Object findByPart(@PathVariable String title) {
        Optional<List<Product>> ans = productRepository.findByNameContaining(title);

        if (ans.isPresent()) {
            return ans;
        }
        else {
            return null;
        }
    }

    @GetMapping("/findBy/{title}/{price}")
    public Object findByPriceAndName(@PathVariable String title, @PathVariable double price) {
        Optional<List<Product>> ans = productRepository.findByNameStartingWithAndPriceGreaterThan(title, price);

        if (ans.isPresent()) {
            return ans;
        }
        else {
            return null;
        }
    }

    @PostMapping("/createProduct")
    public Product createProduct(@RequestBody Product product) {
        ProductCategory category = product.getCategory();
        Optional<ProductCategory> ans = categoryRepository.findById(category.getId());

        if (ans.isEmpty()) {
            category.setId(null);
            category = categoryRepository.save(category);
        }
        else {
            category = ans.get();
        }
        product.setCategory(category);
        product.setId(null);
        return productRepository.save(product);
    }
}
