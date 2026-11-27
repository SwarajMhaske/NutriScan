package project.nutriscan.api;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
public final class RetrofitInstance {
    private static final NutritionAPI API = new Retrofit.Builder()
        .baseUrl("https://world.openfoodfacts.org/api/v3/")
        .addConverterFactory(GsonConverterFactory.create()).build().create(NutritionAPI.class);
    private RetrofitInstance() {}
    public static NutritionAPI getApi() { return API; }
}
