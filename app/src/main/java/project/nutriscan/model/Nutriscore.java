package project.nutriscan.model;

import java.util.List;
import com.google.gson.annotations.SerializedName;

public class Nutriscore {
    @SerializedName("2021")
    private X2021 _2021;
    @SerializedName("2023")
    private X2023 _2023;

    public Nutriscore() {}
    public Nutriscore(X2021 _2021, X2023 _2023) {
        this._2021 = _2021;
        this._2023 = _2023;
    }
    public X2021 get_2021() { return _2021; }
    public void set_2021(X2021 _2021) { this._2021 = _2021; }
    public X2023 get_2023() { return _2023; }
    public void set_2023(X2023 _2023) { this._2023 = _2023; }
}