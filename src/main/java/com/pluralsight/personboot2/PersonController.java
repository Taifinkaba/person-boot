package com.pluralsight.personboot2;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class PersonController {

    PersonRepository repository;

    @Autowired
    public PersonController(PersonRepository repository){
        this.repository = repository;

    }

    @GetMapping("/greeting")
    public String greet(){
        return "hello world";
    }

    @GetMapping("/api/persons")
    public List<Person> getAllPeople(){
        return this.repository.findAll();
    }

    @GetMapping("/api/persons/{id}")
    public Person getPersonById(@PathVariable Long id){
        Optional<Person> optionalPerson = this.repository.findById(id);

        if(optionalPerson.isPresent()){
            return optionalPerson.get();
        } else {
            return null;
        }
    }

    @PostMapping("/api/persons")
    public Person createPerson(@RequestBody Person person){
       return this.repository.save(person);
    }

    @DeleteMapping("/api/persons/{id}")
    public void deletePersonById(@PathVariable Long id){
        this.repository.deleteById(id);
    }

    @PutMapping("/api/persons/{id}")
    public ResponseEntity<Person> updatePersonById(@RequestBody Person person, @PathVariable Long id){
        Person originalPerson = this.repository.findById(id).orElse(null);
        throw new RuntimeException("Not implemented yet... pleeb");
    }





//    @GetMapping("/person")
//    public Person getPerson(){
//        Person p = new Person();
//        p.setName("Tai");
//        p.setAge(26);
//
//        return p;
//    }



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
