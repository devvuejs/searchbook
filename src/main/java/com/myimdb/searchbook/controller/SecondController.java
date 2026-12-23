package com.myimdb.searchbook.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("sc")
public class SecondController {

    @RequestMapping(value ="/firstRequest", method = RequestMethod.GET)
    public String getHello() {
        return "Hello";
    }

    @RequestMapping(value="/val", method = RequestMethod.GET)
    public int getNumber() {
        return 10;
    }
}
