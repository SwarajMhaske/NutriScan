package project.nutriscan;

import android.os.Bundle;
import android.view.View;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;
import androidx.navigation.ui.NavigationUI;

import project.nutriscan.databinding.ActivityMainBinding;
import project.nutriscan.repository.Repository;
import project.nutriscan.viewmodel.NutritionViewModel;
import project.nutriscan.viewmodel.ViewModelFactory;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    public NutritionViewModel viewModel;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        NavHostFragment host = (NavHostFragment) getSupportFragmentManager().findFragmentById(R.id.fragmentContainerView);
        if (host != null) {
            NavController navController = host.getNavController();
            NavigationUI.setupWithNavController(binding.bottomNavigation, navController);
        }

        viewModel = new ViewModelProvider(this, new ViewModelFactory(new Repository())).get(NutritionViewModel.class);
    }

    public NutritionViewModel getViewModel() {
        return viewModel;
    }

    public void showBottomNavigation() {
        if (binding != null) {
            binding.bottomNavigation.setVisibility(View.VISIBLE);
        }
    }

    public void hideBottomNavigation() {
        if (binding != null) {
            binding.bottomNavigation.setVisibility(View.GONE);
        }
    }
}
