package com.myimdb.searchbook.inheritance;

import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import lombok.Getter;
import lombok.Setter;

//@Getter
//@Setter
@Entity(name="mentor_db")
//@PrimaryKeyJoinColumn(name="user_id")
public class Mentor extends User {
    private String companyName;

}
