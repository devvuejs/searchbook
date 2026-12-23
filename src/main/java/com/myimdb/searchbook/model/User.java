//package com.myimdb.searchbook.model;
//
//import jakarta.annotation.PostConstruct;
//import jakarta.annotation.PreDestroy;
//import org.springframework.stereotype.Component;
//
//@Component
//public class User {
//
//    String name;
//    int age;
//
//    public String getName() {
//        return name;
//    }
//
//
//    public void setName(String name) {
//        this.name = name;
//    }
//
//    public int getAge() {
//        return age;
//    }
//
//    public void setAge(int age) {
//        this.age = age;
//    }
//
//
//    public User() {
//        System.out.println("User constructor is invoked ");
//    }
//    @PostConstruct
//    void printAfterCreation() {
//        System.out.println("User printAfterCreation is invoked");
//    }
//    @PreDestroy
//    void beforeDestroy() {
//        System.out.println("User beforeDestroy is invoked");
//    }
//    public User(String name, int age) {
//        this.name = name;
//        this.age = age;
//    }
//}
