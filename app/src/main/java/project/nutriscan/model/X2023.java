package project.nutriscan.model;

import java.util.List;

public class X2023 {
    private Integer category_available;
    private DataX data;
    private String grade;
    private Integer nutrients_available;
    private Integer nutriscore_applicable;
    private Integer nutriscore_computed;
    private Integer score;

    public X2023() {}
    public X2023(Integer category_available, DataX data, String grade, Integer nutrients_available, Integer nutriscore_applicable, Integer nutriscore_computed, Integer score) {
        this.category_available = category_available;
        this.data = data;
        this.grade = grade;
        this.nutrients_available = nutrients_available;
        this.nutriscore_applicable = nutriscore_applicable;
        this.nutriscore_computed = nutriscore_computed;
        this.score = score;
    }
    public Integer getCategory_available() { return category_available; }
    public void setCategory_available(Integer category_available) { this.category_available = category_available; }
    public DataX getData() { return data; }
    public void setData(DataX data) { this.data = data; }
    public String getGrade() { return grade; }
    public void setGrade(String grade) { this.grade = grade; }
    public Integer getNutrients_available() { return nutrients_available; }
    public void setNutrients_available(Integer nutrients_available) { this.nutrients_available = nutrients_available; }
    public Integer getNutriscore_applicable() { return nutriscore_applicable; }
    public void setNutriscore_applicable(Integer nutriscore_applicable) { this.nutriscore_applicable = nutriscore_applicable; }
    public Integer getNutriscore_computed() { return nutriscore_computed; }
    public void setNutriscore_computed(Integer nutriscore_computed) { this.nutriscore_computed = nutriscore_computed; }
    public Integer getScore() { return score; }
    public void setScore(Integer score) { this.score = score; }
}