package com.example.firstdayspring2025;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WelcomeController {


    @GetMapping("/name")
    public String name(){
        return " my name is Fouz";
    }
    @GetMapping("/age")
    public String age(){
        return " my age is 23";
    }
    @GetMapping("/check/status")
    public String check(){
        return " Everything OK";
    }
    @GetMapping("/helth")
    public String helth(){
        return "Server helth is up and running";
    }
    @GetMapping("/names")
    public String[] names(){
        return new String[]{"Fouz","Dr.majd","leena"};
    }
}
