package com.employee.Employee_Hr_Management_REST_API;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

  
@SpringBootApplication
@ComponentScan(basePackages = {"com.employee.Employee-Hr-anagement-REST-API", "controller","model"})
public class App {
    public static void main(String[] args) {
        SpringApplication.run(App.class, args);  // This is correct usage
    }
}




