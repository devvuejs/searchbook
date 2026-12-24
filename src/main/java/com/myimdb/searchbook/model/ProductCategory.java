package com.myimdb.searchbook.model;

import jakarta.persistence.Entity;
import org.springframework.stereotype.Component;

@Entity(name="category_db")
@Component
public class ProductCategory extends BaseModel {

    String name;

}
