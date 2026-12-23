package com.myimdb.searchbook.controller;

import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("fc")
public class MyFirstController {

    @RequestMapping(value ="/firstRequest", method = RequestMethod.GET)
    public String getHello() {
        return "Hello";
    }

    @RequestMapping(value="/val", method = RequestMethod.GET)
    public int getNumber() {
        return 10;
    }

    @GetMapping("/getUser")
    public String getUser(
            @RequestParam(name="firstname") String fname,
            @RequestParam(name = "id") int Id,
            @RequestParam(name = "lastname", required = false) String lastName
    ) {
        return "Returning user of Name is and " + fname + " id is " + Id + " lastName is " + lastName;
    }

    @GetMapping("/getId/{id}")
    public String getUserId(
            @PathVariable(value="id") int id
    ) {
        int newVal =id + 10;
        return "new value is " + newVal;
    }

}
