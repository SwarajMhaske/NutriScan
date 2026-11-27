package project.nutriscan.model;

import java.util.List;

public class AdditiveInfo {
    private String code;
    private String fullName;
    private String category;
    private String safetyInfo;
    private String healthConcerns;

    public AdditiveInfo() {}
    public AdditiveInfo(String code, String fullName, String category, String safetyInfo, String healthConcerns) {
        this.code = code;
        this.fullName = fullName;
        this.category = category;
        this.safetyInfo = safetyInfo;
        this.healthConcerns = healthConcerns;
    }
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public String getSafetyInfo() { return safetyInfo; }
    public void setSafetyInfo(String safetyInfo) { this.safetyInfo = safetyInfo; }
    public String getHealthConcerns() { return healthConcerns; }
    public void setHealthConcerns(String healthConcerns) { this.healthConcerns = healthConcerns; }
}