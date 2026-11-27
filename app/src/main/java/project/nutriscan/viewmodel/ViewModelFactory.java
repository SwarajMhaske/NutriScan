package project.nutriscan.viewmodel;
import androidx.annotation.NonNull;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import project.nutriscan.repository.Repository;
public class ViewModelFactory implements ViewModelProvider.Factory {
    private final Repository repository;
    public ViewModelFactory(Repository repository) { this.repository = repository; }
    @NonNull @Override public <T extends ViewModel> T create(@NonNull Class<T> modelClass) {
        if (modelClass.isAssignableFrom(NutritionViewModel.class)) return (T) new NutritionViewModel(repository);
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}
