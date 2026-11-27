package project.nutriscan.ui;
import android.Manifest;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.view.*;
import android.widget.Toast;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;
import project.nutriscan.R;
import project.nutriscan.databinding.FragmentHomeBinding;
public class HomeFragment extends Fragment {
 private FragmentHomeBinding binding;
 private final ActivityResultLauncher<String> cameraPermissionRequestLauncher=registerForActivityResult(new ActivityResultContracts.RequestPermission(), granted->{if(granted) navigate(); else Toast.makeText(requireContext(),"Go to settings and enable camera permission to use this feature",Toast.LENGTH_SHORT).show();});
 @Override public View onCreateView(LayoutInflater inflater,ViewGroup container,Bundle state){
  binding=FragmentHomeBinding.inflate(inflater,container,false);
  ((AppCompatActivity)requireActivity()).getSupportActionBar().setTitle("Home");
  binding.scanBarcode.setOnClickListener(v->handleCameraPermission());
  binding.SearchBarcode.setOnClickListener(v->{String barcode=binding.editTextBarcode.getText().toString().trim(); if(barcode.isEmpty()) Toast.makeText(getContext(),"Please enter a barcode",Toast.LENGTH_SHORT).show(); else if(isValidEan(barcode)) NavHostFragment.findNavController(this).navigate(HomeFragmentDirections.actionHomeScreenToProductDetailFragment().setBarcode(barcode)); else Toast.makeText(getContext(),"Barcode must be a valid 13 digit EAN",Toast.LENGTH_SHORT).show();});
  return binding.getRoot();
 }
 private void navigate(){NavHostFragment.findNavController(this).navigate(R.id.action_HomeScreen_to_scanBarcodeFragment);}
 private void handleCameraPermission(){if(ContextCompat.checkSelfPermission(requireContext(),Manifest.permission.CAMERA)==PackageManager.PERMISSION_GRANTED)navigate();else cameraPermissionRequestLauncher.launch(Manifest.permission.CAMERA);}
 private boolean isValidEan(String code){if(code.length()!=13)return false;int sum=0;for(int i=0;i<12;i++){char c=code.charAt(i);if(!Character.isDigit(c))return false;sum+=(c-'0')*(i%2==0?1:3);}return Character.isDigit(code.charAt(12))&&(10-sum%10)%10==code.charAt(12)-'0';}
 @Override public void onDestroyView(){super.onDestroyView();binding=null;}
}
