package ru.task2.model;

public class Circle extends AbstractShape {
    private double radius;

    public Circle(String name) {
        super(name);
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }
}
