package com.jt.di;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
// @Scope(value = "singleton")
public class Car {

    // Field Based Injection
    // ---------------------
    // @Autowired
    private Engine engine;

    // Setter Based Injection
    // ----------------------
    // @Autowired
    // public void setEngine(Engine engine) {
    //     System.out.println("Setter method called - DI");
    //     this.engine = engine;
    // }

    // Constructer Based Injection
    // ---------------------------
    @Autowired
    public Car(Engine engine) {
        System.out.println("Constructer is called - DI");
        this.engine = engine;
    }

    public Car() {
    }

    public void runCar() {
        engine.startEngine();
        System.out.println("Car is running");
    }
}

// Dependency Injection (DI) - It is a mechanism through which Spring container assigns the address of the beans to a reference variable.
// @Autowired - It gives the instruction to the SpringContainer to assign the address of the Engine class bean in the engine reference.