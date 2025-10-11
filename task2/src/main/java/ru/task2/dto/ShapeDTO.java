package ru.task2.dto;

import java.util.ArrayList;
import java.util.List;

public class ShapeDTO {
    private String shapeName;
    private List<Double> shapeParams = new ArrayList<>();

    public ShapeDTO() {
    }

    public ShapeDTO(String shapeName, List<Double> shapeParams) {
        this.shapeName = shapeName;
        this.shapeParams = shapeParams;
    }

    public String getShapeName() {
        return shapeName;
    }

    public void setShapeName(String shapeName) {
        this.shapeName = shapeName;
    }

    public List<Double> getShapeParams() {
        return shapeParams;
    }

    public void setShapeParams(List<Double> shapeParams) {
        this.shapeParams = shapeParams;
    }

}
