package project.nutriscan.model;

import java.util.List;

public class Result {
    private String id;
    private String lc_name;
    private String name;

    public Result() {}
    public Result(String id, String lc_name, String name) {
        this.id = id;
        this.lc_name = lc_name;
        this.name = name;
    }
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getLc_name() { return lc_name; }
    public void setLc_name(String lc_name) { this.lc_name = lc_name; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}