package project.nutriscan.model;

import java.util.List;
import com.google.gson.annotations.SerializedName;

public class NutrientLevels {
    private String fat;
    private String salt;
    @SerializedName("saturated-fat")
    private String saturatedFat;
    private String sugars;

    public NutrientLevels() {}
    public NutrientLevels(String fat, String salt, String saturatedFat, String sugars) {
        this.fat = fat;
        this.salt = salt;
        this.saturatedFat = saturatedFat;
        this.sugars = sugars;
    }
    public String getFat() { return fat; }
    public void setFat(String fat) { this.fat = fat; }
    public String getSalt() { return salt; }
    public void setSalt(String salt) { this.salt = salt; }
    public String getSaturatedFat() { return saturatedFat; }
    public void setSaturatedFat(String saturatedFat) { this.saturatedFat = saturatedFat; }
    public String getSugars() { return sugars; }
    public void setSugars(String sugars) { this.sugars = sugars; }
}