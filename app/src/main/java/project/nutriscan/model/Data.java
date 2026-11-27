package project.nutriscan.model;

import java.util.List;

public class Data {
    private Integer energy;
    private Integer energy_points;
    private Integer energy_value;
    private Double fiber;
    private Integer fiber_points;
    private Double fiber_value;
    private Double fruits_vegetables_nuts_colza_walnut_olive_oils;
    private Integer fruits_vegetables_nuts_colza_walnut_olive_oils_points;
    private Double fruits_vegetables_nuts_colza_walnut_olive_oils_value;
    private Integer is_beverage;
    private Integer is_cheese;
    private Integer is_fat;
    private Integer is_water;
    private Integer negative_points;
    private Integer positive_points;
    private Double proteins;
    private Integer proteins_points;
    private Double proteins_value;
    private Double saturated_fat;
    private Integer saturated_fat_points;
    private Double saturated_fat_value;
    private Integer sodium;
    private Integer sodium_points;
    private Integer sodium_value;
    private Integer sugars;
    private Integer sugars_points;
    private Integer sugars_value;

    public Data() {}
    public Data(Integer energy, Integer energy_points, Integer energy_value, Double fiber, Integer fiber_points, Double fiber_value, Double fruits_vegetables_nuts_colza_walnut_olive_oils, Integer fruits_vegetables_nuts_colza_walnut_olive_oils_points, Double fruits_vegetables_nuts_colza_walnut_olive_oils_value, Integer is_beverage, Integer is_cheese, Integer is_fat, Integer is_water, Integer negative_points, Integer positive_points, Double proteins, Integer proteins_points, Double proteins_value, Double saturated_fat, Integer saturated_fat_points, Double saturated_fat_value, Integer sodium, Integer sodium_points, Integer sodium_value, Integer sugars, Integer sugars_points, Integer sugars_value) {
        this.energy = energy;
        this.energy_points = energy_points;
        this.energy_value = energy_value;
        this.fiber = fiber;
        this.fiber_points = fiber_points;
        this.fiber_value = fiber_value;
        this.fruits_vegetables_nuts_colza_walnut_olive_oils = fruits_vegetables_nuts_colza_walnut_olive_oils;
        this.fruits_vegetables_nuts_colza_walnut_olive_oils_points = fruits_vegetables_nuts_colza_walnut_olive_oils_points;
        this.fruits_vegetables_nuts_colza_walnut_olive_oils_value = fruits_vegetables_nuts_colza_walnut_olive_oils_value;
        this.is_beverage = is_beverage;
        this.is_cheese = is_cheese;
        this.is_fat = is_fat;
        this.is_water = is_water;
        this.negative_points = negative_points;
        this.positive_points = positive_points;
        this.proteins = proteins;
        this.proteins_points = proteins_points;
        this.proteins_value = proteins_value;
        this.saturated_fat = saturated_fat;
        this.saturated_fat_points = saturated_fat_points;
        this.saturated_fat_value = saturated_fat_value;
        this.sodium = sodium;
        this.sodium_points = sodium_points;
        this.sodium_value = sodium_value;
        this.sugars = sugars;
        this.sugars_points = sugars_points;
        this.sugars_value = sugars_value;
    }
    public Integer getEnergy() { return energy; }
    public void setEnergy(Integer energy) { this.energy = energy; }
    public Integer getEnergy_points() { return energy_points; }
    public void setEnergy_points(Integer energy_points) { this.energy_points = energy_points; }
    public Integer getEnergy_value() { return energy_value; }
    public void setEnergy_value(Integer energy_value) { this.energy_value = energy_value; }
    public Double getFiber() { return fiber; }
    public void setFiber(Double fiber) { this.fiber = fiber; }
    public Integer getFiber_points() { return fiber_points; }
    public void setFiber_points(Integer fiber_points) { this.fiber_points = fiber_points; }
    public Double getFiber_value() { return fiber_value; }
    public void setFiber_value(Double fiber_value) { this.fiber_value = fiber_value; }
    public Double getFruits_vegetables_nuts_colza_walnut_olive_oils() { return fruits_vegetables_nuts_colza_walnut_olive_oils; }
    public void setFruits_vegetables_nuts_colza_walnut_olive_oils(Double fruits_vegetables_nuts_colza_walnut_olive_oils) { this.fruits_vegetables_nuts_colza_walnut_olive_oils = fruits_vegetables_nuts_colza_walnut_olive_oils; }
    public Integer getFruits_vegetables_nuts_colza_walnut_olive_oils_points() { return fruits_vegetables_nuts_colza_walnut_olive_oils_points; }
    public void setFruits_vegetables_nuts_colza_walnut_olive_oils_points(Integer fruits_vegetables_nuts_colza_walnut_olive_oils_points) { this.fruits_vegetables_nuts_colza_walnut_olive_oils_points = fruits_vegetables_nuts_colza_walnut_olive_oils_points; }
    public Double getFruits_vegetables_nuts_colza_walnut_olive_oils_value() { return fruits_vegetables_nuts_colza_walnut_olive_oils_value; }
    public void setFruits_vegetables_nuts_colza_walnut_olive_oils_value(Double fruits_vegetables_nuts_colza_walnut_olive_oils_value) { this.fruits_vegetables_nuts_colza_walnut_olive_oils_value = fruits_vegetables_nuts_colza_walnut_olive_oils_value; }
    public Integer getIs_beverage() { return is_beverage; }
    public void setIs_beverage(Integer is_beverage) { this.is_beverage = is_beverage; }
    public Integer getIs_cheese() { return is_cheese; }
    public void setIs_cheese(Integer is_cheese) { this.is_cheese = is_cheese; }
    public Integer getIs_fat() { return is_fat; }
    public void setIs_fat(Integer is_fat) { this.is_fat = is_fat; }
    public Integer getIs_water() { return is_water; }
    public void setIs_water(Integer is_water) { this.is_water = is_water; }
    public Integer getNegative_points() { return negative_points; }
    public void setNegative_points(Integer negative_points) { this.negative_points = negative_points; }
    public Integer getPositive_points() { return positive_points; }
    public void setPositive_points(Integer positive_points) { this.positive_points = positive_points; }
    public Double getProteins() { return proteins; }
    public void setProteins(Double proteins) { this.proteins = proteins; }
    public Integer getProteins_points() { return proteins_points; }
    public void setProteins_points(Integer proteins_points) { this.proteins_points = proteins_points; }
    public Double getProteins_value() { return proteins_value; }
    public void setProteins_value(Double proteins_value) { this.proteins_value = proteins_value; }
    public Double getSaturated_fat() { return saturated_fat; }
    public void setSaturated_fat(Double saturated_fat) { this.saturated_fat = saturated_fat; }
    public Integer getSaturated_fat_points() { return saturated_fat_points; }
    public void setSaturated_fat_points(Integer saturated_fat_points) { this.saturated_fat_points = saturated_fat_points; }
    public Double getSaturated_fat_value() { return saturated_fat_value; }
    public void setSaturated_fat_value(Double saturated_fat_value) { this.saturated_fat_value = saturated_fat_value; }
    public Integer getSodium() { return sodium; }
    public void setSodium(Integer sodium) { this.sodium = sodium; }
    public Integer getSodium_points() { return sodium_points; }
    public void setSodium_points(Integer sodium_points) { this.sodium_points = sodium_points; }
    public Integer getSodium_value() { return sodium_value; }
    public void setSodium_value(Integer sodium_value) { this.sodium_value = sodium_value; }
    public Integer getSugars() { return sugars; }
    public void setSugars(Integer sugars) { this.sugars = sugars; }
    public Integer getSugars_points() { return sugars_points; }
    public void setSugars_points(Integer sugars_points) { this.sugars_points = sugars_points; }
    public Integer getSugars_value() { return sugars_value; }
    public void setSugars_value(Integer sugars_value) { this.sugars_value = sugars_value; }
}