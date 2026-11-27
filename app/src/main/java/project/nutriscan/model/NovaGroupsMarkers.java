package project.nutriscan.model;

import java.util.List;
import com.google.gson.annotations.SerializedName;

public class NovaGroupsMarkers {
    @SerializedName("3")
    private List<List<String>> _3;
    @SerializedName("4")
    private List<List<String>> _4;

    public NovaGroupsMarkers() {}
    public NovaGroupsMarkers(List<List<String>> _3, List<List<String>> _4) {
        this._3 = _3;
        this._4 = _4;
    }
    public List<List<String>> get_3() { return _3; }
    public void set_3(List<List<String>> _3) { this._3 = _3; }
    public List<List<String>> get_4() { return _4; }
    public void set_4(List<List<String>> _4) { this._4 = _4; }
}