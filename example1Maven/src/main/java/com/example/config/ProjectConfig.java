package com.example.config;
import com.example.beans.Vehicle;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
/**
 * Configuration class for defining beans in the Spring application context.
 */
@Configuration
public class ProjectConfig {
    /**
     * A bean that creates and configures a Vehicle object.
     * @return
     */
    @Bean
    Vehicle vehicle() {
        var vehicle = new Vehicle();
        vehicle.setName("Car");
        return vehicle;
    }

    /**
     * A simple bean that returns a greeting string.
     * @return
     */
    @Bean
    String hello() {
        return "Hello World";
    }

}
