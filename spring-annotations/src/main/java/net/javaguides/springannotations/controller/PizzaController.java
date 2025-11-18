package net.javaguides.springannotations.controller;

import org.springframework.stereotype.Component;

@Component // Marks this class as a Spring-managed component (bean)
public class PizzaController {

    // Simple method returning a message
    public String getPizza() {
        return "Hot Pizza!";
    }
}
