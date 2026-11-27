package project.nutriscan.ui;
import android.content.Intent;import android.os.Bundle;import android.os.Handler;import android.os.Looper;import androidx.appcompat.app.AppCompatActivity;import project.nutriscan.MainActivity;import project.nutriscan.R;
public class SplashScreen extends AppCompatActivity {@Override protected void onCreate(Bundle b){super.onCreate(b);setContentView(R.layout.activity_splash_screen);if(getSupportActionBar()!=null)getSupportActionBar().hide();new Handler(Looper.getMainLooper()).postDelayed(()->{startActivity(new Intent(this,MainActivity.class));finish();},1500);}}
