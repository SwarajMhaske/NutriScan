package project.nutriscan.repository;
import project.nutriscan.api.RetrofitInstance;
import project.nutriscan.model.NutritionResponse;
import retrofit2.Call;
public class Repository {
    public Call<NutritionResponse> searchProduct(String barcode, String fields) {
        return RetrofitInstance.getApi().searchProduct(barcode, fields);
    }
}
