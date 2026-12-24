package com.myimdb.searchbook.inheritance;

import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

//@Getter
//@Setter
@Entity(name="instructor_db")
public class Instructor extends User {
    private int avgRating;
}
