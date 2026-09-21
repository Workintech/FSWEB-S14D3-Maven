package org.example.company;

public class Holden extends Car {

    public Holden(int cylinders, String name) {
        super(cylinders, name);
    }

    @Override
    public String startEngine() {
        System.out.println(getClass().getSimpleName() + ": engine is starting");
        return "the Holden's engine is starting";
    }

    @Override
    public String accelerate() {
        System.out.println(getClass().getSimpleName() + ": is accelerating");
        return "the Holden is accelerating";
    }

    @Override
    public String brake() {
        System.out.println(getClass().getSimpleName() + ": is braking");
        return "the Holden is braking";
    }
}