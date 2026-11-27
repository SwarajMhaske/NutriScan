package project.nutriscan.model;

import java.util.List;
import com.google.gson.annotations.SerializedName;

public class Nutriments {
    private Double carbohydrates;
    private Double carbohydrates_100g;
    private Double carbohydrates_serving;
    private String carbohydrates_unit;
    private Double carbohydrates_value;
    @SerializedName("carbon-footprint-from-known-ingredients_100g")
    private Double carbon_footprint_from_known_ingredients_100g;
    @SerializedName("carbon-footprint-from-known-ingredients_product")
    private Double carbon_footprint_from_known_ingredients_product;
    @SerializedName("carbon-footprint-from-known-ingredients_serving")
    private Double carbon_footprint_from_known_ingredients_serving;
    private Double energy;
    @SerializedName("energy-kcal")
    private Double energy_kcal;
    @SerializedName("energy-kcal_100g")
    private Double energy_kcal_100g;
    @SerializedName("energy-kcal_serving")
    private Double energy_kcal_serving;
    @SerializedName("energy-kcal_unit")
    private String energy_kcal_unit;
    @SerializedName("energy-kcal_value")
    private Double energy_kcal_value;
    @SerializedName("energy-kcal_value_computed")
    private Double energy_kcal_value_computed;
    private Double energy_kj;
    @SerializedName("energy-kj_100g")
    private Double energy_kj_100g;
    @SerializedName("energy-kj_serving")
    private Double energy_kj_serving;
    @SerializedName("energy-kj_unit")
    private String energy_kj_unit;
    @SerializedName("energy-kj_value")
    private Double energy_kj_value;
    @SerializedName("energy-kj_value_computed")
    private Double energy_kj_value_computed;
    private Double energy_100g;
    private Double energy_serving;
    private String energy_unit;
    private Double energy_value;
    private Double fat;
    private Double fat_100g;
    private Double fat_serving;
    private String fat_unit;
    private Double fat_value;
    private Double fiber;
    private Double fiber_100g;
    private Double fiber_serving;
    private String fiber_unit;
    private Double fiber_value;
    @SerializedName("fruits-vegetables-legumes-estimate-from-ingredients_100g")
    private Double fruits_vegetables_legumes_estimate_from_ingredients_100g;
    @SerializedName("fruits-vegetables-legumes-estimate-from-ingredients_serving")
    private Double fruits_vegetables_legumes_estimate_from_ingredients_serving;
    @SerializedName("fruits-vegetables-nuts-estimate-from-ingredients_100g")
    private Double fruits_vegetables_nuts_estimate_from_ingredients_100g;
    @SerializedName("fruits-vegetables-nuts-estimate-from-ingredients_serving")
    private Double fruits_vegetables_nuts_estimate_from_ingredients_serving;
    @SerializedName("nova-group")
    private Double nova_group;
    @SerializedName("nova-group_100g")
    private Double nova_group_100g;
    @SerializedName("nova-group_serving")
    private Double nova_group_serving;
    @SerializedName("nutrition-score-fr")
    private Double nutrition_score_fr;
    @SerializedName("nutrition-score-fr_100g")
    private Double nutrition_score_fr_100g;
    private Double proteins;
    private Double proteins_100g;
    private Double proteins_serving;
    private String proteins_unit;
    private Double proteins_value;
    private Double salt;
    private Double salt_100g;
    private Double salt_serving;
    private String salt_unit;
    private Double salt_value;
    @SerializedName("saturated-fat")
    private Double saturated_fat;
    @SerializedName("saturated-fat_100g")
    private Double saturated_fat_100g;
    @SerializedName("saturated-fat_serving")
    private Double saturated_fat_serving;
    @SerializedName("saturated-fat_unit")
    private String saturated_fat_unit;
    @SerializedName("saturated-fat_value")
    private Double saturated_fat_value;
    private Double sodium;
    private Double sodium_100g;
    private Double sodium_serving;
    private String sodium_unit;
    private Double sodium_value;
    private Double sugars;
    private Double sugars_100g;
    private Double sugars_serving;
    private String sugars_unit;
    private Double sugars_value;

    public Nutriments() {}
    public Nutriments(Double carbohydrates, Double carbohydrates_100g, Double carbohydrates_serving, String carbohydrates_unit, Double carbohydrates_value, Double carbon_footprint_from_known_ingredients_100g, Double carbon_footprint_from_known_ingredients_product, Double carbon_footprint_from_known_ingredients_serving, Double energy, Double energy_kcal, Double energy_kcal_100g, Double energy_kcal_serving, String energy_kcal_unit, Double energy_kcal_value, Double energy_kcal_value_computed, Double energy_kj, Double energy_kj_100g, Double energy_kj_serving, String energy_kj_unit, Double energy_kj_value, Double energy_kj_value_computed, Double energy_100g, Double energy_serving, String energy_unit, Double energy_value, Double fat, Double fat_100g, Double fat_serving, String fat_unit, Double fat_value, Double fiber, Double fiber_100g, Double fiber_serving, String fiber_unit, Double fiber_value, Double fruits_vegetables_legumes_estimate_from_ingredients_100g, Double fruits_vegetables_legumes_estimate_from_ingredients_serving, Double fruits_vegetables_nuts_estimate_from_ingredients_100g, Double fruits_vegetables_nuts_estimate_from_ingredients_serving, Double nova_group, Double nova_group_100g, Double nova_group_serving, Double nutrition_score_fr, Double nutrition_score_fr_100g, Double proteins, Double proteins_100g, Double proteins_serving, String proteins_unit, Double proteins_value, Double salt, Double salt_100g, Double salt_serving, String salt_unit, Double salt_value, Double saturated_fat, Double saturated_fat_100g, Double saturated_fat_serving, String saturated_fat_unit, Double saturated_fat_value, Double sodium, Double sodium_100g, Double sodium_serving, String sodium_unit, Double sodium_value, Double sugars, Double sugars_100g, Double sugars_serving, String sugars_unit, Double sugars_value) {
        this.carbohydrates = carbohydrates;
        this.carbohydrates_100g = carbohydrates_100g;
        this.carbohydrates_serving = carbohydrates_serving;
        this.carbohydrates_unit = carbohydrates_unit;
        this.carbohydrates_value = carbohydrates_value;
        this.carbon_footprint_from_known_ingredients_100g = carbon_footprint_from_known_ingredients_100g;
        this.carbon_footprint_from_known_ingredients_product = carbon_footprint_from_known_ingredients_product;
        this.carbon_footprint_from_known_ingredients_serving = carbon_footprint_from_known_ingredients_serving;
        this.energy = energy;
        this.energy_kcal = energy_kcal;
        this.energy_kcal_100g = energy_kcal_100g;
        this.energy_kcal_serving = energy_kcal_serving;
        this.energy_kcal_unit = energy_kcal_unit;
        this.energy_kcal_value = energy_kcal_value;
        this.energy_kcal_value_computed = energy_kcal_value_computed;
        this.energy_kj = energy_kj;
        this.energy_kj_100g = energy_kj_100g;
        this.energy_kj_serving = energy_kj_serving;
        this.energy_kj_unit = energy_kj_unit;
        this.energy_kj_value = energy_kj_value;
        this.energy_kj_value_computed = energy_kj_value_computed;
        this.energy_100g = energy_100g;
        this.energy_serving = energy_serving;
        this.energy_unit = energy_unit;
        this.energy_value = energy_value;
        this.fat = fat;
        this.fat_100g = fat_100g;
        this.fat_serving = fat_serving;
        this.fat_unit = fat_unit;
        this.fat_value = fat_value;
        this.fiber = fiber;
        this.fiber_100g = fiber_100g;
        this.fiber_serving = fiber_serving;
        this.fiber_unit = fiber_unit;
        this.fiber_value = fiber_value;
        this.fruits_vegetables_legumes_estimate_from_ingredients_100g = fruits_vegetables_legumes_estimate_from_ingredients_100g;
        this.fruits_vegetables_legumes_estimate_from_ingredients_serving = fruits_vegetables_legumes_estimate_from_ingredients_serving;
        this.fruits_vegetables_nuts_estimate_from_ingredients_100g = fruits_vegetables_nuts_estimate_from_ingredients_100g;
        this.fruits_vegetables_nuts_estimate_from_ingredients_serving = fruits_vegetables_nuts_estimate_from_ingredients_serving;
        this.nova_group = nova_group;
        this.nova_group_100g = nova_group_100g;
        this.nova_group_serving = nova_group_serving;
        this.nutrition_score_fr = nutrition_score_fr;
        this.nutrition_score_fr_100g = nutrition_score_fr_100g;
        this.proteins = proteins;
        this.proteins_100g = proteins_100g;
        this.proteins_serving = proteins_serving;
        this.proteins_unit = proteins_unit;
        this.proteins_value = proteins_value;
        this.salt = salt;
        this.salt_100g = salt_100g;
        this.salt_serving = salt_serving;
        this.salt_unit = salt_unit;
        this.salt_value = salt_value;
        this.saturated_fat = saturated_fat;
        this.saturated_fat_100g = saturated_fat_100g;
        this.saturated_fat_serving = saturated_fat_serving;
        this.saturated_fat_unit = saturated_fat_unit;
        this.saturated_fat_value = saturated_fat_value;
        this.sodium = sodium;
        this.sodium_100g = sodium_100g;
        this.sodium_serving = sodium_serving;
        this.sodium_unit = sodium_unit;
        this.sodium_value = sodium_value;
        this.sugars = sugars;
        this.sugars_100g = sugars_100g;
        this.sugars_serving = sugars_serving;
        this.sugars_unit = sugars_unit;
        this.sugars_value = sugars_value;
    }
    public Double getCarbohydrates() { return carbohydrates; }
    public void setCarbohydrates(Double carbohydrates) { this.carbohydrates = carbohydrates; }
    public Double getCarbohydrates_100g() { return carbohydrates_100g; }
    public void setCarbohydrates_100g(Double carbohydrates_100g) { this.carbohydrates_100g = carbohydrates_100g; }
    public Double getCarbohydrates_serving() { return carbohydrates_serving; }
    public void setCarbohydrates_serving(Double carbohydrates_serving) { this.carbohydrates_serving = carbohydrates_serving; }
    public String getCarbohydrates_unit() { return carbohydrates_unit; }
    public void setCarbohydrates_unit(String carbohydrates_unit) { this.carbohydrates_unit = carbohydrates_unit; }
    public Double getCarbohydrates_value() { return carbohydrates_value; }
    public void setCarbohydrates_value(Double carbohydrates_value) { this.carbohydrates_value = carbohydrates_value; }
    public Double getCarbon_footprint_from_known_ingredients_100g() { return carbon_footprint_from_known_ingredients_100g; }
    public void setCarbon_footprint_from_known_ingredients_100g(Double carbon_footprint_from_known_ingredients_100g) { this.carbon_footprint_from_known_ingredients_100g = carbon_footprint_from_known_ingredients_100g; }
    public Double getCarbon_footprint_from_known_ingredients_product() { return carbon_footprint_from_known_ingredients_product; }
    public void setCarbon_footprint_from_known_ingredients_product(Double carbon_footprint_from_known_ingredients_product) { this.carbon_footprint_from_known_ingredients_product = carbon_footprint_from_known_ingredients_product; }
    public Double getCarbon_footprint_from_known_ingredients_serving() { return carbon_footprint_from_known_ingredients_serving; }
    public void setCarbon_footprint_from_known_ingredients_serving(Double carbon_footprint_from_known_ingredients_serving) { this.carbon_footprint_from_known_ingredients_serving = carbon_footprint_from_known_ingredients_serving; }
    public Double getEnergy() { return energy; }
    public void setEnergy(Double energy) { this.energy = energy; }
    public Double getEnergy_kcal() { return energy_kcal; }
    public void setEnergy_kcal(Double energy_kcal) { this.energy_kcal = energy_kcal; }
    public Double getEnergy_kcal_100g() { return energy_kcal_100g; }
    public void setEnergy_kcal_100g(Double energy_kcal_100g) { this.energy_kcal_100g = energy_kcal_100g; }
    public Double getEnergy_kcal_serving() { return energy_kcal_serving; }
    public void setEnergy_kcal_serving(Double energy_kcal_serving) { this.energy_kcal_serving = energy_kcal_serving; }
    public String getEnergy_kcal_unit() { return energy_kcal_unit; }
    public void setEnergy_kcal_unit(String energy_kcal_unit) { this.energy_kcal_unit = energy_kcal_unit; }
    public Double getEnergy_kcal_value() { return energy_kcal_value; }
    public void setEnergy_kcal_value(Double energy_kcal_value) { this.energy_kcal_value = energy_kcal_value; }
    public Double getEnergy_kcal_value_computed() { return energy_kcal_value_computed; }
    public void setEnergy_kcal_value_computed(Double energy_kcal_value_computed) { this.energy_kcal_value_computed = energy_kcal_value_computed; }
    public Double getEnergy_kj() { return energy_kj; }
    public void setEnergy_kj(Double energy_kj) { this.energy_kj = energy_kj; }
    public Double getEnergy_kj_100g() { return energy_kj_100g; }
    public void setEnergy_kj_100g(Double energy_kj_100g) { this.energy_kj_100g = energy_kj_100g; }
    public Double getEnergy_kj_serving() { return energy_kj_serving; }
    public void setEnergy_kj_serving(Double energy_kj_serving) { this.energy_kj_serving = energy_kj_serving; }
    public String getEnergy_kj_unit() { return energy_kj_unit; }
    public void setEnergy_kj_unit(String energy_kj_unit) { this.energy_kj_unit = energy_kj_unit; }
    public Double getEnergy_kj_value() { return energy_kj_value; }
    public void setEnergy_kj_value(Double energy_kj_value) { this.energy_kj_value = energy_kj_value; }
    public Double getEnergy_kj_value_computed() { return energy_kj_value_computed; }
    public void setEnergy_kj_value_computed(Double energy_kj_value_computed) { this.energy_kj_value_computed = energy_kj_value_computed; }
    public Double getEnergy_100g() { return energy_100g; }
    public void setEnergy_100g(Double energy_100g) { this.energy_100g = energy_100g; }
    public Double getEnergy_serving() { return energy_serving; }
    public void setEnergy_serving(Double energy_serving) { this.energy_serving = energy_serving; }
    public String getEnergy_unit() { return energy_unit; }
    public void setEnergy_unit(String energy_unit) { this.energy_unit = energy_unit; }
    public Double getEnergy_value() { return energy_value; }
    public void setEnergy_value(Double energy_value) { this.energy_value = energy_value; }
    public Double getFat() { return fat; }
    public void setFat(Double fat) { this.fat = fat; }
    public Double getFat_100g() { return fat_100g; }
    public void setFat_100g(Double fat_100g) { this.fat_100g = fat_100g; }
    public Double getFat_serving() { return fat_serving; }
    public void setFat_serving(Double fat_serving) { this.fat_serving = fat_serving; }
    public String getFat_unit() { return fat_unit; }
    public void setFat_unit(String fat_unit) { this.fat_unit = fat_unit; }
    public Double getFat_value() { return fat_value; }
    public void setFat_value(Double fat_value) { this.fat_value = fat_value; }
    public Double getFiber() { return fiber; }
    public void setFiber(Double fiber) { this.fiber = fiber; }
    public Double getFiber_100g() { return fiber_100g; }
    public void setFiber_100g(Double fiber_100g) { this.fiber_100g = fiber_100g; }
    public Double getFiber_serving() { return fiber_serving; }
    public void setFiber_serving(Double fiber_serving) { this.fiber_serving = fiber_serving; }
    public String getFiber_unit() { return fiber_unit; }
    public void setFiber_unit(String fiber_unit) { this.fiber_unit = fiber_unit; }
    public Double getFiber_value() { return fiber_value; }
    public void setFiber_value(Double fiber_value) { this.fiber_value = fiber_value; }
    public Double getFruits_vegetables_legumes_estimate_from_ingredients_100g() { return fruits_vegetables_legumes_estimate_from_ingredients_100g; }
    public void setFruits_vegetables_legumes_estimate_from_ingredients_100g(Double fruits_vegetables_legumes_estimate_from_ingredients_100g) { this.fruits_vegetables_legumes_estimate_from_ingredients_100g = fruits_vegetables_legumes_estimate_from_ingredients_100g; }
    public Double getFruits_vegetables_legumes_estimate_from_ingredients_serving() { return fruits_vegetables_legumes_estimate_from_ingredients_serving; }
    public void setFruits_vegetables_legumes_estimate_from_ingredients_serving(Double fruits_vegetables_legumes_estimate_from_ingredients_serving) { this.fruits_vegetables_legumes_estimate_from_ingredients_serving = fruits_vegetables_legumes_estimate_from_ingredients_serving; }
    public Double getFruits_vegetables_nuts_estimate_from_ingredients_100g() { return fruits_vegetables_nuts_estimate_from_ingredients_100g; }
    public void setFruits_vegetables_nuts_estimate_from_ingredients_100g(Double fruits_vegetables_nuts_estimate_from_ingredients_100g) { this.fruits_vegetables_nuts_estimate_from_ingredients_100g = fruits_vegetables_nuts_estimate_from_ingredients_100g; }
    public Double getFruits_vegetables_nuts_estimate_from_ingredients_serving() { return fruits_vegetables_nuts_estimate_from_ingredients_serving; }
    public void setFruits_vegetables_nuts_estimate_from_ingredients_serving(Double fruits_vegetables_nuts_estimate_from_ingredients_serving) { this.fruits_vegetables_nuts_estimate_from_ingredients_serving = fruits_vegetables_nuts_estimate_from_ingredients_serving; }
    public Double getNova_group() { return nova_group; }
    public void setNova_group(Double nova_group) { this.nova_group = nova_group; }
    public Double getNova_group_100g() { return nova_group_100g; }
    public void setNova_group_100g(Double nova_group_100g) { this.nova_group_100g = nova_group_100g; }
    public Double getNova_group_serving() { return nova_group_serving; }
    public void setNova_group_serving(Double nova_group_serving) { this.nova_group_serving = nova_group_serving; }
    public Double getNutrition_score_fr() { return nutrition_score_fr; }
    public void setNutrition_score_fr(Double nutrition_score_fr) { this.nutrition_score_fr = nutrition_score_fr; }
    public Double getNutrition_score_fr_100g() { return nutrition_score_fr_100g; }
    public void setNutrition_score_fr_100g(Double nutrition_score_fr_100g) { this.nutrition_score_fr_100g = nutrition_score_fr_100g; }
    public Double getProteins() { return proteins; }
    public void setProteins(Double proteins) { this.proteins = proteins; }
    public Double getProteins_100g() { return proteins_100g; }
    public void setProteins_100g(Double proteins_100g) { this.proteins_100g = proteins_100g; }
    public Double getProteins_serving() { return proteins_serving; }
    public void setProteins_serving(Double proteins_serving) { this.proteins_serving = proteins_serving; }
    public String getProteins_unit() { return proteins_unit; }
    public void setProteins_unit(String proteins_unit) { this.proteins_unit = proteins_unit; }
    public Double getProteins_value() { return proteins_value; }
    public void setProteins_value(Double proteins_value) { this.proteins_value = proteins_value; }
    public Double getSalt() { return salt; }
    public void setSalt(Double salt) { this.salt = salt; }
    public Double getSalt_100g() { return salt_100g; }
    public void setSalt_100g(Double salt_100g) { this.salt_100g = salt_100g; }
    public Double getSalt_serving() { return salt_serving; }
    public void setSalt_serving(Double salt_serving) { this.salt_serving = salt_serving; }
    public String getSalt_unit() { return salt_unit; }
    public void setSalt_unit(String salt_unit) { this.salt_unit = salt_unit; }
    public Double getSalt_value() { return salt_value; }
    public void setSalt_value(Double salt_value) { this.salt_value = salt_value; }
    public Double getSaturated_fat() { return saturated_fat; }
    public void setSaturated_fat(Double saturated_fat) { this.saturated_fat = saturated_fat; }
    public Double getSaturated_fat_100g() { return saturated_fat_100g; }
    public void setSaturated_fat_100g(Double saturated_fat_100g) { this.saturated_fat_100g = saturated_fat_100g; }
    public Double getSaturated_fat_serving() { return saturated_fat_serving; }
    public void setSaturated_fat_serving(Double saturated_fat_serving) { this.saturated_fat_serving = saturated_fat_serving; }
    public String getSaturated_fat_unit() { return saturated_fat_unit; }
    public void setSaturated_fat_unit(String saturated_fat_unit) { this.saturated_fat_unit = saturated_fat_unit; }
    public Double getSaturated_fat_value() { return saturated_fat_value; }
    public void setSaturated_fat_value(Double saturated_fat_value) { this.saturated_fat_value = saturated_fat_value; }
    public Double getSodium() { return sodium; }
    public void setSodium(Double sodium) { this.sodium = sodium; }
    public Double getSodium_100g() { return sodium_100g; }
    public void setSodium_100g(Double sodium_100g) { this.sodium_100g = sodium_100g; }
    public Double getSodium_serving() { return sodium_serving; }
    public void setSodium_serving(Double sodium_serving) { this.sodium_serving = sodium_serving; }
    public String getSodium_unit() { return sodium_unit; }
    public void setSodium_unit(String sodium_unit) { this.sodium_unit = sodium_unit; }
    public Double getSodium_value() { return sodium_value; }
    public void setSodium_value(Double sodium_value) { this.sodium_value = sodium_value; }
    public Double getSugars() { return sugars; }
    public void setSugars(Double sugars) { this.sugars = sugars; }
    public Double getSugars_100g() { return sugars_100g; }
    public void setSugars_100g(Double sugars_100g) { this.sugars_100g = sugars_100g; }
    public Double getSugars_serving() { return sugars_serving; }
    public void setSugars_serving(Double sugars_serving) { this.sugars_serving = sugars_serving; }
    public String getSugars_unit() { return sugars_unit; }
    public void setSugars_unit(String sugars_unit) { this.sugars_unit = sugars_unit; }
    public Double getSugars_value() { return sugars_value; }
    public void setSugars_value(Double sugars_value) { this.sugars_value = sugars_value; }
}