package project.nutriscan.viewmodel;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import project.nutriscan.model.NutritionResponse;
import project.nutriscan.repository.Repository;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
public class NutritionViewModel extends ViewModel {
    public final MutableLiveData<NutritionResponse> productDetails = new MutableLiveData<>();
    private final Repository repository;
    public NutritionViewModel(Repository repository) { this.repository = repository; }
    public void searchProduct(String barcode, String fields) {
        repository.searchProduct(barcode, fields).enqueue(new Callback<NutritionResponse>() {
            @Override public void onResponse(Call<NutritionResponse> call, Response<NutritionResponse> response) {
                if (response.isSuccessful() && response.body() != null) productDetails.postValue(response.body());
            }
            @Override public void onFailure(Call<NutritionResponse> call, Throwable t) { }
        });
    }
}
