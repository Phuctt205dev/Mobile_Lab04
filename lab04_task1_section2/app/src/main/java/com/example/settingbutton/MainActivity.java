package com.example.settingbutton;


import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;


import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;


public class MainActivity extends AppCompatActivity {


    private Button buttonStartSetting;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        buttonStartSetting = findViewById(R.id.buttonStartSetting);


        buttonStartSetting.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, MySettingsActivity.class));
        });
    }


    @Override
    protected void onResume() {
        super.onResume();
        applyBackground();
    }


    private void applyBackground() {
        SharedPreferences prefs = getSharedPreferences("MyColorPrefs", MODE_PRIVATE);
        boolean isRed = prefs.getBoolean("background_red", false);


        if (isRed) {
            getWindow().getDecorView().setBackgroundColor(
                    ContextCompat.getColor(this, android.R.color.holo_red_dark)
            );
        } else {
            getWindow().getDecorView().setBackgroundColor(
                    ContextCompat.getColor(this, android.R.color.holo_blue_dark)
            );
        }
    }
}