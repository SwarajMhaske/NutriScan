package project.nutriscan.model;

import java.util.List;

public class NutriscoreData {
    private ComponentsX components;
    private Integer count_proteins;
    private String count_proteins_reason;
    private String grade;
    private Integer is_beverage;
    private Integer is_cheese;
    private Integer is_fat_oil_nuts_seeds;
    private Integer is_red_meat_product;
    private Integer is_water;
    private Integer negative_points;
    private Integer negative_points_max;
    private List<String> positive_nutrients;
    private Integer positive_points;
    private Integer positive_points_max;
    private Integer score;

    public NutriscoreData() {}
    public NutriscoreData(ComponentsX components, Integer count_proteins, String count_proteins_reason, String grade, Integer is_beverage, Integer is_cheese, Integer is_fat_oil_nuts_seeds, Integer is_red_meat_product, Integer is_water, Integer negative_points, Integer negative_points_max, List<String> positive_nutrients, Integer positive_points, Integer positive_points_max, Integer score) {
        this.components = components;
        this.count_proteins = count_proteins;
        this.count_proteins_reason = count_proteins_reason;
        this.grade = grade;
        this.is_beverage = is_beverage;
        this.is_cheese = is_cheese;
        this.is_fat_oil_nuts_seeds = is_fat_oil_nuts_seeds;
        this.is_red_meat_product = is_red_meat_product;
        this.is_water = is_water;
        this.negative_points = negative_points;
        this.negative_points_max = negative_points_max;
        this.positive_nutrients = positive_nutrients;
        this.positive_points = positive_points;
        this.positive_points_max = positive_points_max;
        this.score = score;
    }
    public ComponentsX getComponents() { return components; }
    public void setComponents(ComponentsX components) { this.components = components; }
    public Integer getCount_proteins() { return count_proteins; }
    public void setCount_proteins(Integer count_proteins) { this.count_proteins = count_proteins; }
    public String getCount_proteins_reason() { return count_proteins_reason; }
    public void setCount_proteins_reason(String count_proteins_reason) { this.count_proteins_reason = count_proteins_reason; }
    public String getGrade() { return grade; }
    public void setGrade(String grade) { this.grade = grade; }
    public Integer getIs_beverage() { return is_beverage; }
    public void setIs_beverage(Integer is_beverage) { this.is_beverage = is_beverage; }
    public Integer getIs_cheese() { return is_cheese; }
    public void setIs_cheese(Integer is_cheese) { this.is_cheese = is_cheese; }
    public Integer getIs_fat_oil_nuts_seeds() { return is_fat_oil_nuts_seeds; }
    public void setIs_fat_oil_nuts_seeds(Integer is_fat_oil_nuts_seeds) { this.is_fat_oil_nuts_seeds = is_fat_oil_nuts_seeds; }
    public Integer getIs_red_meat_product() { return is_red_meat_product; }
    public void setIs_red_meat_product(Integer is_red_meat_product) { this.is_red_meat_product = is_red_meat_product; }
    public Integer getIs_water() { return is_water; }
    public void setIs_water(Integer is_water) { this.is_water = is_water; }
    public Integer getNegative_points() { return negative_points; }
    public void setNegative_points(Integer negative_points) { this.negative_points = negative_points; }
    public Integer getNegative_points_max() { return negative_points_max; }
    public void setNegative_points_max(Integer negative_points_max) { this.negative_points_max = negative_points_max; }
    public List<String> getPositive_nutrients() { return positive_nutrients; }
    public void setPositive_nutrients(List<String> positive_nutrients) { this.positive_nutrients = positive_nutrients; }
    public Integer getPositive_points() { return positive_points; }
    public void setPositive_points(Integer positive_points) { this.positive_points = positive_points; }
    public Integer getPositive_points_max() { return positive_points_max; }
    public void setPositive_points_max(Integer positive_points_max) { this.positive_points_max = positive_points_max; }
    public Integer getScore() { return score; }
    public void setScore(Integer score) { this.score = score; }
}