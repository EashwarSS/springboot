package com.spring;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.beans.ConstructorProperties;

@Component
public class Alien {

    @Value("21")
    private int age;
//    private Laptop lap;
//    @Autowired
//    @Qualifier("desktop")
    private Computer com;
    public Alien(){
        System.out.println("Alien object created");
    }

//    public Alien(int age) {
//        System.out.println("para constructor called");
//        this.age = age;
//    }

//    @ConstructorProperties({"lap", "age"})
//    public Alien(Laptop lap, int age) {
//        this.lap = lap;
//        this.age = age;
//    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

//    public Laptop getLap() {
//        return lap;
//    }
//
//    public void setLap(Laptop lap) {
//        this.lap = lap;
//    }


    public Computer getCom() {
        return com;
    }

    @Autowired
    public void setCom(Computer com) {
        this.com = com;
    }

    public void code(){
        System.out.println("coding");
//        lap.compile();
        com.compile();
    }

}
