package com.myimdb.searchbook.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Component;

@Entity(name="product_db")
@Component
@Getter
@Setter
public class Product extends BaseModel {



    String name;
    String description;
    String imageUrl;
    Double price;
    @ManyToOne
    ProductCategory category;


}
