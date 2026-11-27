package project.nutriscan.model;

import java.util.List;

public class NutritionResponse {
    private String code;
    private List<Object> errors;
    private Product product;
    private Result result;
    private String status;
    private List<Object> warnings;

    public NutritionResponse() {}
    public NutritionResponse(String code, List<Object> errors, Product product, Result result, String status, List<Object> warnings) {
        this.code = code;
        this.errors = errors;
        this.product = product;
        this.result = result;
        this.status = status;
        this.warnings = warnings;
    }
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    public List<Object> getErrors() { return errors; }
    public void setErrors(List<Object> errors) { this.errors = errors; }
    public Product getProduct() { return product; }
    public void setProduct(Product product) { this.product = product; }
    public Result getResult() { return result; }
    public void setResult(Result result) { this.result = result; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public List<Object> getWarnings() { return warnings; }
    public void setWarnings(List<Object> warnings) { this.warnings = warnings; }
}