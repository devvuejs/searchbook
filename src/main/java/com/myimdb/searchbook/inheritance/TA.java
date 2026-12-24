package com.myimdb.searchbook.inheritance;


import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import lombok.Getter;
import lombok.Setter;

//@Getter
//@Setter
@Entity(name="ta_db")
//@PrimaryKeyJoinColumn(name="user_id")
public class TA extends User{
    private int noOfHelpRequests;

}
