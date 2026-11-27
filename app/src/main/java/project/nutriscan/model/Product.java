package project.nutriscan.model;

import java.util.List;

public class Product {
    private String _id;
    private List<String> _keywords;
    private String id;
    private String allergens;
    private List<String> additives_tags;
    private List<String> nutrient_levels_tags;
    private String ingredients_text_en;
    private String countries;
    private String ecoscore_grade;
    private Integer ecoscore_score;
    private String image_front_small_url;
    private String image_front_thumb_url;
    private String image_front_url;
    private String image_ingredients_small_url;
    private String image_ingredients_thumb_url;
    private String image_ingredients_url;
    private String image_nutrition_small_url;
    private String image_nutrition_thumb_url;
    private String image_nutrition_url;
    private String image_small_url;
    private String image_thumb_url;
    private String image_url;
    private Integer ingredients_non_nutritive_sweeteners_n;
    private List<String> ingredients_original_tags;
    private Integer ingredients_percent_analysis;
    private Integer ingredients_sweeteners_n;
    private List<String> ingredients_tags;
    private String ingredients_text;
    private String ingredients_text_fr;
    private String ingredients_text_with_allergens;
    private String ingredients_text_with_allergens_fr;
    private List<String> ingredients_without_ciqual_codes;
    private Integer ingredients_without_ciqual_codes_n;
    private List<String> ingredients_without_ecobalyse_ids;
    private Integer ingredients_without_ecobalyse_ids_n;
    private String interface_version_created;
    private String interface_version_modified;
    private Integer known_ingredients_n;
    private String labels;
    private String lc;
    private String link;
    private List<Object> main_countries_tags;
    private List<Object> manufacturing_places_tags;
    private String max_imgid;
    private List<Object> minerals_tags;
    private List<String> misc_tags;
    private String no_nutrition_data;
    private Integer nova_group;
    private String nova_group_debug;
    private String nova_groups;
    private NovaGroupsMarkers nova_groups_markers;
    private List<String> nova_groups_tags;
    private List<Object> nucleotides_tags;
    private NutrientLevels nutrient_levels;
    private Nutriments nutriments;
    private Nutriscore nutriscore;
    private List<String> nutriscore_2021_tags;
    private List<String> nutriscore_2023_tags;
    private NutriscoreData nutriscore_data;
    private String nutriscore_grade;
    private Integer nutriscore_score;
    private Integer nutriscore_score_opposite;
    private List<String> nutriscore_tags;
    private String manufacturing_places;
    private String product_name;
    private String brands;

    public Product() {}
    public Product(String _id, List<String> _keywords, String id, String allergens, List<String> additives_tags, List<String> nutrient_levels_tags, String ingredients_text_en, String countries, String ecoscore_grade, Integer ecoscore_score, String image_front_small_url, String image_front_thumb_url, String image_front_url, String image_ingredients_small_url, String image_ingredients_thumb_url, String image_ingredients_url, String image_nutrition_small_url, String image_nutrition_thumb_url, String image_nutrition_url, String image_small_url, String image_thumb_url, String image_url, Integer ingredients_non_nutritive_sweeteners_n, List<String> ingredients_original_tags, Integer ingredients_percent_analysis, Integer ingredients_sweeteners_n, List<String> ingredients_tags, String ingredients_text, String ingredients_text_fr, String ingredients_text_with_allergens, String ingredients_text_with_allergens_fr, List<String> ingredients_without_ciqual_codes, Integer ingredients_without_ciqual_codes_n, List<String> ingredients_without_ecobalyse_ids, Integer ingredients_without_ecobalyse_ids_n, String interface_version_created, String interface_version_modified, Integer known_ingredients_n, String labels, String lc, String link, List<Object> main_countries_tags, List<Object> manufacturing_places_tags, String max_imgid, List<Object> minerals_tags, List<String> misc_tags, String no_nutrition_data, Integer nova_group, String nova_group_debug, String nova_groups, NovaGroupsMarkers nova_groups_markers, List<String> nova_groups_tags, List<Object> nucleotides_tags, NutrientLevels nutrient_levels, Nutriments nutriments, Nutriscore nutriscore, List<String> nutriscore_2021_tags, List<String> nutriscore_2023_tags, NutriscoreData nutriscore_data, String nutriscore_grade, Integer nutriscore_score, Integer nutriscore_score_opposite, List<String> nutriscore_tags, String manufacturing_places, String product_name, String brands) {
        this._id = _id;
        this._keywords = _keywords;
        this.id = id;
        this.allergens = allergens;
        this.additives_tags = additives_tags;
        this.nutrient_levels_tags = nutrient_levels_tags;
        this.ingredients_text_en = ingredients_text_en;
        this.countries = countries;
        this.ecoscore_grade = ecoscore_grade;
        this.ecoscore_score = ecoscore_score;
        this.image_front_small_url = image_front_small_url;
        this.image_front_thumb_url = image_front_thumb_url;
        this.image_front_url = image_front_url;
        this.image_ingredients_small_url = image_ingredients_small_url;
        this.image_ingredients_thumb_url = image_ingredients_thumb_url;
        this.image_ingredients_url = image_ingredients_url;
        this.image_nutrition_small_url = image_nutrition_small_url;
        this.image_nutrition_thumb_url = image_nutrition_thumb_url;
        this.image_nutrition_url = image_nutrition_url;
        this.image_small_url = image_small_url;
        this.image_thumb_url = image_thumb_url;
        this.image_url = image_url;
        this.ingredients_non_nutritive_sweeteners_n = ingredients_non_nutritive_sweeteners_n;
        this.ingredients_original_tags = ingredients_original_tags;
        this.ingredients_percent_analysis = ingredients_percent_analysis;
        this.ingredients_sweeteners_n = ingredients_sweeteners_n;
        this.ingredients_tags = ingredients_tags;
        this.ingredients_text = ingredients_text;
        this.ingredients_text_fr = ingredients_text_fr;
        this.ingredients_text_with_allergens = ingredients_text_with_allergens;
        this.ingredients_text_with_allergens_fr = ingredients_text_with_allergens_fr;
        this.ingredients_without_ciqual_codes = ingredients_without_ciqual_codes;
        this.ingredients_without_ciqual_codes_n = ingredients_without_ciqual_codes_n;
        this.ingredients_without_ecobalyse_ids = ingredients_without_ecobalyse_ids;
        this.ingredients_without_ecobalyse_ids_n = ingredients_without_ecobalyse_ids_n;
        this.interface_version_created = interface_version_created;
        this.interface_version_modified = interface_version_modified;
        this.known_ingredients_n = known_ingredients_n;
        this.labels = labels;
        this.lc = lc;
        this.link = link;
        this.main_countries_tags = main_countries_tags;
        this.manufacturing_places_tags = manufacturing_places_tags;
        this.max_imgid = max_imgid;
        this.minerals_tags = minerals_tags;
        this.misc_tags = misc_tags;
        this.no_nutrition_data = no_nutrition_data;
        this.nova_group = nova_group;
        this.nova_group_debug = nova_group_debug;
        this.nova_groups = nova_groups;
        this.nova_groups_markers = nova_groups_markers;
        this.nova_groups_tags = nova_groups_tags;
        this.nucleotides_tags = nucleotides_tags;
        this.nutrient_levels = nutrient_levels;
        this.nutriments = nutriments;
        this.nutriscore = nutriscore;
        this.nutriscore_2021_tags = nutriscore_2021_tags;
        this.nutriscore_2023_tags = nutriscore_2023_tags;
        this.nutriscore_data = nutriscore_data;
        this.nutriscore_grade = nutriscore_grade;
        this.nutriscore_score = nutriscore_score;
        this.nutriscore_score_opposite = nutriscore_score_opposite;
        this.nutriscore_tags = nutriscore_tags;
        this.manufacturing_places = manufacturing_places;
        this.product_name = product_name;
        this.brands = brands;
    }
    public String get_id() { return _id; }
    public void set_id(String _id) { this._id = _id; }
    public List<String> get_keywords() { return _keywords; }
    public void set_keywords(List<String> _keywords) { this._keywords = _keywords; }
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getAllergens() { return allergens; }
    public void setAllergens(String allergens) { this.allergens = allergens; }
    public List<String> getAdditives_tags() { return additives_tags; }
    public void setAdditives_tags(List<String> additives_tags) { this.additives_tags = additives_tags; }
    public List<String> getNutrient_levels_tags() { return nutrient_levels_tags; }
    public void setNutrient_levels_tags(List<String> nutrient_levels_tags) { this.nutrient_levels_tags = nutrient_levels_tags; }
    public String getIngredients_text_en() { return ingredients_text_en; }
    public void setIngredients_text_en(String ingredients_text_en) { this.ingredients_text_en = ingredients_text_en; }
    public String getCountries() { return countries; }
    public void setCountries(String countries) { this.countries = countries; }
    public String getEcoscore_grade() { return ecoscore_grade; }
    public void setEcoscore_grade(String ecoscore_grade) { this.ecoscore_grade = ecoscore_grade; }
    public Integer getEcoscore_score() { return ecoscore_score; }
    public void setEcoscore_score(Integer ecoscore_score) { this.ecoscore_score = ecoscore_score; }
    public String getImage_front_small_url() { return image_front_small_url; }
    public void setImage_front_small_url(String image_front_small_url) { this.image_front_small_url = image_front_small_url; }
    public String getImage_front_thumb_url() { return image_front_thumb_url; }
    public void setImage_front_thumb_url(String image_front_thumb_url) { this.image_front_thumb_url = image_front_thumb_url; }
    public String getImage_front_url() { return image_front_url; }
    public void setImage_front_url(String image_front_url) { this.image_front_url = image_front_url; }
    public String getImage_ingredients_small_url() { return image_ingredients_small_url; }
    public void setImage_ingredients_small_url(String image_ingredients_small_url) { this.image_ingredients_small_url = image_ingredients_small_url; }
    public String getImage_ingredients_thumb_url() { return image_ingredients_thumb_url; }
    public void setImage_ingredients_thumb_url(String image_ingredients_thumb_url) { this.image_ingredients_thumb_url = image_ingredients_thumb_url; }
    public String getImage_ingredients_url() { return image_ingredients_url; }
    public void setImage_ingredients_url(String image_ingredients_url) { this.image_ingredients_url = image_ingredients_url; }
    public String getImage_nutrition_small_url() { return image_nutrition_small_url; }
    public void setImage_nutrition_small_url(String image_nutrition_small_url) { this.image_nutrition_small_url = image_nutrition_small_url; }
    public String getImage_nutrition_thumb_url() { return image_nutrition_thumb_url; }
    public void setImage_nutrition_thumb_url(String image_nutrition_thumb_url) { this.image_nutrition_thumb_url = image_nutrition_thumb_url; }
    public String getImage_nutrition_url() { return image_nutrition_url; }
    public void setImage_nutrition_url(String image_nutrition_url) { this.image_nutrition_url = image_nutrition_url; }
    public String getImage_small_url() { return image_small_url; }
    public void setImage_small_url(String image_small_url) { this.image_small_url = image_small_url; }
    public String getImage_thumb_url() { return image_thumb_url; }
    public void setImage_thumb_url(String image_thumb_url) { this.image_thumb_url = image_thumb_url; }
    public String getImage_url() { return image_url; }
    public void setImage_url(String image_url) { this.image_url = image_url; }
    public Integer getIngredients_non_nutritive_sweeteners_n() { return ingredients_non_nutritive_sweeteners_n; }
    public void setIngredients_non_nutritive_sweeteners_n(Integer ingredients_non_nutritive_sweeteners_n) { this.ingredients_non_nutritive_sweeteners_n = ingredients_non_nutritive_sweeteners_n; }
    public List<String> getIngredients_original_tags() { return ingredients_original_tags; }
    public void setIngredients_original_tags(List<String> ingredients_original_tags) { this.ingredients_original_tags = ingredients_original_tags; }
    public Integer getIngredients_percent_analysis() { return ingredients_percent_analysis; }
    public void setIngredients_percent_analysis(Integer ingredients_percent_analysis) { this.ingredients_percent_analysis = ingredients_percent_analysis; }
    public Integer getIngredients_sweeteners_n() { return ingredients_sweeteners_n; }
    public void setIngredients_sweeteners_n(Integer ingredients_sweeteners_n) { this.ingredients_sweeteners_n = ingredients_sweeteners_n; }
    public List<String> getIngredients_tags() { return ingredients_tags; }
    public void setIngredients_tags(List<String> ingredients_tags) { this.ingredients_tags = ingredients_tags; }
    public String getIngredients_text() { return ingredients_text; }
    public void setIngredients_text(String ingredients_text) { this.ingredients_text = ingredients_text; }
    public String getIngredients_text_fr() { return ingredients_text_fr; }
    public void setIngredients_text_fr(String ingredients_text_fr) { this.ingredients_text_fr = ingredients_text_fr; }
    public String getIngredients_text_with_allergens() { return ingredients_text_with_allergens; }
    public void setIngredients_text_with_allergens(String ingredients_text_with_allergens) { this.ingredients_text_with_allergens = ingredients_text_with_allergens; }
    public String getIngredients_text_with_allergens_fr() { return ingredients_text_with_allergens_fr; }
    public void setIngredients_text_with_allergens_fr(String ingredients_text_with_allergens_fr) { this.ingredients_text_with_allergens_fr = ingredients_text_with_allergens_fr; }
    public List<String> getIngredients_without_ciqual_codes() { return ingredients_without_ciqual_codes; }
    public void setIngredients_without_ciqual_codes(List<String> ingredients_without_ciqual_codes) { this.ingredients_without_ciqual_codes = ingredients_without_ciqual_codes; }
    public Integer getIngredients_without_ciqual_codes_n() { return ingredients_without_ciqual_codes_n; }
    public void setIngredients_without_ciqual_codes_n(Integer ingredients_without_ciqual_codes_n) { this.ingredients_without_ciqual_codes_n = ingredients_without_ciqual_codes_n; }
    public List<String> getIngredients_without_ecobalyse_ids() { return ingredients_without_ecobalyse_ids; }
    public void setIngredients_without_ecobalyse_ids(List<String> ingredients_without_ecobalyse_ids) { this.ingredients_without_ecobalyse_ids = ingredients_without_ecobalyse_ids; }
    public Integer getIngredients_without_ecobalyse_ids_n() { return ingredients_without_ecobalyse_ids_n; }
    public void setIngredients_without_ecobalyse_ids_n(Integer ingredients_without_ecobalyse_ids_n) { this.ingredients_without_ecobalyse_ids_n = ingredients_without_ecobalyse_ids_n; }
    public String getInterface_version_created() { return interface_version_created; }
    public void setInterface_version_created(String interface_version_created) { this.interface_version_created = interface_version_created; }
    public String getInterface_version_modified() { return interface_version_modified; }
    public void setInterface_version_modified(String interface_version_modified) { this.interface_version_modified = interface_version_modified; }
    public Integer getKnown_ingredients_n() { return known_ingredients_n; }
    public void setKnown_ingredients_n(Integer known_ingredients_n) { this.known_ingredients_n = known_ingredients_n; }
    public String getLabels() { return labels; }
    public void setLabels(String labels) { this.labels = labels; }
    public String getLc() { return lc; }
    public void setLc(String lc) { this.lc = lc; }
    public String getLink() { return link; }
    public void setLink(String link) { this.link = link; }
    public List<Object> getMain_countries_tags() { return main_countries_tags; }
    public void setMain_countries_tags(List<Object> main_countries_tags) { this.main_countries_tags = main_countries_tags; }
    public List<Object> getManufacturing_places_tags() { return manufacturing_places_tags; }
    public void setManufacturing_places_tags(List<Object> manufacturing_places_tags) { this.manufacturing_places_tags = manufacturing_places_tags; }
    public String getMax_imgid() { return max_imgid; }
    public void setMax_imgid(String max_imgid) { this.max_imgid = max_imgid; }
    public List<Object> getMinerals_tags() { return minerals_tags; }
    public void setMinerals_tags(List<Object> minerals_tags) { this.minerals_tags = minerals_tags; }
    public List<String> getMisc_tags() { return misc_tags; }
    public void setMisc_tags(List<String> misc_tags) { this.misc_tags = misc_tags; }
    public String getNo_nutrition_data() { return no_nutrition_data; }
    public void setNo_nutrition_data(String no_nutrition_data) { this.no_nutrition_data = no_nutrition_data; }
    public Integer getNova_group() { return nova_group; }
    public void setNova_group(Integer nova_group) { this.nova_group = nova_group; }
    public String getNova_group_debug() { return nova_group_debug; }
    public void setNova_group_debug(String nova_group_debug) { this.nova_group_debug = nova_group_debug; }
    public String getNova_groups() { return nova_groups; }
    public void setNova_groups(String nova_groups) { this.nova_groups = nova_groups; }
    public NovaGroupsMarkers getNova_groups_markers() { return nova_groups_markers; }
    public void setNova_groups_markers(NovaGroupsMarkers nova_groups_markers) { this.nova_groups_markers = nova_groups_markers; }
    public List<String> getNova_groups_tags() { return nova_groups_tags; }
    public void setNova_groups_tags(List<String> nova_groups_tags) { this.nova_groups_tags = nova_groups_tags; }
    public List<Object> getNucleotides_tags() { return nucleotides_tags; }
    public void setNucleotides_tags(List<Object> nucleotides_tags) { this.nucleotides_tags = nucleotides_tags; }
    public NutrientLevels getNutrient_levels() { return nutrient_levels; }
    public void setNutrient_levels(NutrientLevels nutrient_levels) { this.nutrient_levels = nutrient_levels; }
    public Nutriments getNutriments() { return nutriments; }
    public void setNutriments(Nutriments nutriments) { this.nutriments = nutriments; }
    public Nutriscore getNutriscore() { return nutriscore; }
    public void setNutriscore(Nutriscore nutriscore) { this.nutriscore = nutriscore; }
    public List<String> getNutriscore_2021_tags() { return nutriscore_2021_tags; }
    public void setNutriscore_2021_tags(List<String> nutriscore_2021_tags) { this.nutriscore_2021_tags = nutriscore_2021_tags; }
    public List<String> getNutriscore_2023_tags() { return nutriscore_2023_tags; }
    public void setNutriscore_2023_tags(List<String> nutriscore_2023_tags) { this.nutriscore_2023_tags = nutriscore_2023_tags; }
    public NutriscoreData getNutriscore_data() { return nutriscore_data; }
    public void setNutriscore_data(NutriscoreData nutriscore_data) { this.nutriscore_data = nutriscore_data; }
    public String getNutriscore_grade() { return nutriscore_grade; }
    public void setNutriscore_grade(String nutriscore_grade) { this.nutriscore_grade = nutriscore_grade; }
    public Integer getNutriscore_score() { return nutriscore_score; }
    public void setNutriscore_score(Integer nutriscore_score) { this.nutriscore_score = nutriscore_score; }
    public Integer getNutriscore_score_opposite() { return nutriscore_score_opposite; }
    public void setNutriscore_score_opposite(Integer nutriscore_score_opposite) { this.nutriscore_score_opposite = nutriscore_score_opposite; }
    public List<String> getNutriscore_tags() { return nutriscore_tags; }
    public void setNutriscore_tags(List<String> nutriscore_tags) { this.nutriscore_tags = nutriscore_tags; }
    public String getManufacturing_places() { return manufacturing_places; }
    public void setManufacturing_places(String manufacturing_places) { this.manufacturing_places = manufacturing_places; }
    public String getProduct_name() { return product_name; }
    public void setProduct_name(String product_name) { this.product_name = product_name; }
    public String getBrands() { return brands; }
    public void setBrands(String brands) { this.brands = brands; }
}