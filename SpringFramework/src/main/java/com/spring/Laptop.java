package com.spring;

import org.springframework.stereotype.Component;

@Component
//@Component("laptop")
public class Laptop implements Computer {
    public Laptop() {
        System.out.println("Laptop object created");
    }

    @Override
    public void compile() {
        System.out.println("compiled");
    }
}
