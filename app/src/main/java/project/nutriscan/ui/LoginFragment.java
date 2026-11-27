package project.nutriscan.ui;
import android.os.Bundle;import android.util.Patterns;import android.view.*;import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;import androidx.fragment.app.Fragment;import androidx.navigation.fragment.NavHostFragment;
import project.nutriscan.MainActivity;import project.nutriscan.R;import project.nutriscan.databinding.FragmentLoginBinding;
public class LoginFragment extends Fragment {
 private FragmentLoginBinding binding;
 @Override public View onCreateView(LayoutInflater inflater,ViewGroup container,Bundle state){binding=FragmentLoginBinding.inflate(inflater,container,false);((AppCompatActivity)requireActivity()).getSupportActionBar().hide();((MainActivity)requireActivity()).hideBottomNavigation();
 binding.loginUser.setOnClickListener(v->{if(validateFields())Toast.makeText(requireContext(),"Logged in Successfully",Toast.LENGTH_SHORT).show();});
 binding.register.setOnClickListener(v->NavHostFragment.findNavController(this).navigate(R.id.action_login_to_register));return binding.getRoot();}
 private boolean validateFields(){String email=binding.emailLogin.getText().toString().trim(),password=binding.passwordLogin.getText().toString().trim();if(email.isEmpty()){binding.emailLogin.setError("Email is required");binding.emailLogin.requestFocus();return false;}if(!Patterns.EMAIL_ADDRESS.matcher(email).matches()){binding.emailLogin.setError("Please enter a valid email");return false;}if(password.isEmpty()){binding.passwordLogin.setError("Password is required");binding.passwordLogin.requestFocus();return false;}if(password.length()<8){binding.passwordLogin.setError("Password must be at least 8 characters");return false;}return true;}
 @Override public void onDestroyView(){super.onDestroyView();binding=null;}
}
