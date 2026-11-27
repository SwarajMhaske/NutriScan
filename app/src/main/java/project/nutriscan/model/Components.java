package project.nutriscan.model;

import java.util.List;

public class Components {
    private List<Negative> negative;
    private List<Positive> positive;

    public Components() {}
    public Components(List<Negative> negative, List<Positive> positive) {
        this.negative = negative;
        this.positive = positive;
    }
    public List<Negative> getNegative() { return negative; }
    public void setNegative(List<Negative> negative) { this.negative = negative; }
    public List<Positive> getPositive() { return positive; }
    public void setPositive(List<Positive> positive) { this.positive = positive; }
}