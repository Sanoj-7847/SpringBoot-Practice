package com.jt.bean_life_cycle;

import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Component
public class Hello {
    public Hello() {
        System.out.println("Hello Object is constructed");
    }

    @PostConstruct
    public void init() {
        System.out.println("init method of Hello class");
    }

    @PreDestroy
    public void destroyHello() {
        System.out.println("Hello Object destroyed");
    }

}
