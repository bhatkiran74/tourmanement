package com.mico.tourmanement.service;


import com.mico.tourmanement.entity.Person;
import com.mico.tourmanement.repository.PersonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PersonService {

    @Autowired
    private PersonRepository personRepository;

    public Person createPerson(Person person){

        Person person1 =  new Person();

        person1.setName(person.getName());
        person1.setAddress(person.getAddress());
        person1.setAge(person.getAge());

        return personRepository.save(person);
    }



}
