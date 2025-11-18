package net.javaguides.springannotations;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import net.javaguides.springannotations.controller.PizzaController;

@SpringBootApplication // Tells Spring Boot to start the app and scan for components
public class SpringAnnotationsApplication {

    public static void main(String[] args) {
        // Start the Spring application and get the application context
        var context = SpringApplication.run(SpringAnnotationsApplication.class, args);

        // Ask Spring to give us the PizzaController bean
        PizzaController pizzaController = context.getBean(PizzaController.class);

        // Call a method on the controller and print the result
        System.out.println(pizzaController.getPizza());
    }

}