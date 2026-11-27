package project.nutriscan.ui;
import android.os.Bundle;import android.view.*;import androidx.fragment.app.Fragment;import androidx.navigation.fragment.NavHostFragment;import androidx.recyclerview.widget.LinearLayoutManager;import java.util.*;import project.nutriscan.databinding.FragmentAdditivesDetailBinding;import project.nutriscan.model.AdditiveInfo;import project.nutriscan.utils.UtilityFunctions;
public class AdditivesDetailFragment extends Fragment {private FragmentAdditivesDetailBinding binding;
 @Override public View onCreateView(LayoutInflater i,ViewGroup c,Bundle s){binding=FragmentAdditivesDetailBinding.inflate(i,c,false);return binding.getRoot();}
 @Override public void onViewCreated(View v,Bundle s){String[] tags=AdditivesDetailFragmentArgs.fromBundle(getArguments()).getAdditives();List<AdditiveInfo> items=new ArrayList<>();if(tags!=null)for(String tag:tags)items.add(UtilityFunctions.getFullAdditiveInfo(tag));AdditivesDetailAdapter adapter=new AdditivesDetailAdapter();binding.recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));binding.recyclerView.setAdapter(adapter);adapter.submitList(items);}
 @Override public void onDestroyView(){super.onDestroyView();binding=null;}
}
