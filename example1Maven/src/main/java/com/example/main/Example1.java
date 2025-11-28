package com.example.main;

import com.example.beans.Vehicle;
import com.example.config.ProjectConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Example1 {
    public static void main(String[] args) {
        Vehicle vehicle=new Vehicle();
        vehicle.setName("honda");
        System.out.println("Vehicle Name: " + vehicle.getName());
        var context=new AnnotationConfigApplicationContext(ProjectConfig.class);
        Vehicle v=context.getBean(Vehicle.class);
        System.out.println("Bean Vehicle Name: " + v.getName());
        String str=context.getBean(String.class);
        System.out.println("Bean String: " + str);
    }
}
