package project.nutriscan.model;

import java.util.List;

public class Positive {
    private String id;
    private Integer points;
    private Integer points_max;
    private String unit;
    private Double value;

    public Positive() {}
    public Positive(String id, Integer points, Integer points_max, String unit, Double value) {
        this.id = id;
        this.points = points;
        this.points_max = points_max;
        this.unit = unit;
        this.value = value;
    }
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public Integer getPoints() { return points; }
    public void setPoints(Integer points) { this.points = points; }
    public Integer getPoints_max() { return points_max; }
    public void setPoints_max(Integer points_max) { this.points_max = points_max; }
    public String getUnit() { return unit; }
    public void setUnit(String unit) { this.unit = unit; }
    public Double getValue() { return value; }
    public void setValue(Double value) { this.value = value; }
}