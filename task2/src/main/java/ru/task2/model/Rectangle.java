package ru.task2.model;

public class Rectangle extends AbstractShape {
    private double height;
    private double width;

    public Rectangle(String name) {
        super(name);
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = width;
    }
}
