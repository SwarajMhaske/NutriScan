package project.nutriscan.model;

import java.util.List;

public class ComponentsX {
    private List<Negative> negative;

    public ComponentsX() {}
    public ComponentsX(List<Negative> negative) {
        this.negative = negative;
    }
    public List<Negative> getNegative() { return negative; }
    public void setNegative(List<Negative> negative) { this.negative = negative; }
}