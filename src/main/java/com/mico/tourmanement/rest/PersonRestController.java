package com.mico.tourmanement.rest;


import com.mico.tourmanement.entity.Person;
import com.mico.tourmanement.service.PersonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/person")
public class PersonRestController {


    @Autowired
    private PersonService personService;


    @PostMapping("/create")
    ResponseEntity<Person> createPerson(@RequestBody Person person){
        return new ResponseEntity<>(personService.createPerson(person), HttpStatus.CREATED);
    }


}
