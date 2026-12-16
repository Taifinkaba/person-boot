package com.pluralsight.personboot2;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PersonController {

    public PersonController(){

    }
    @GetMapping("/greeting")
    public String greet(){
        return "hello world";
    }

    @GetMapping("/person")
    public Person getPerson(){
        Person p = new Person();
        p.setName("Tai");
        p.setAge(26);

        return p;
    }



    @GetMapping("/homepage")
    public String home(){
        return "Welcome to the home page";
    }

    @GetMapping("/aboutme")
    public String aboutme(){
        return "LONG LONG AGO SOMEWHERE ON A ROCK A CHILD WAS BORN";
    }

    @GetMapping("/contact")
    public String contact(){
        return "I GOT 2 PHONES";
    }
}
