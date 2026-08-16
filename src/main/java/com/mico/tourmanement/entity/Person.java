package com.mico.tourmanement.entity;


import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "person")
@Data
public class Person {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long personId;

    @Column
    private String name;

    @Column
    private String address;

    @Column
    private int age;
}
