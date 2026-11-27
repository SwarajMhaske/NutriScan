package project.nutriscan.api;
import project.nutriscan.model.NutritionResponse;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;
import retrofit2.http.Query;
public interface NutritionAPI {
    @GET("product/{barcode}")
    Call<NutritionResponse> searchProduct(@Path("barcode") String barcode, @Query("fields") String fields);
}
