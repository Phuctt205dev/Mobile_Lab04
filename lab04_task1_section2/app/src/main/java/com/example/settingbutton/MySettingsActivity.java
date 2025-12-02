package com.example.settingbutton;


import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;


import androidx.appcompat.app.AppCompatActivity;
import androidx.preference.CheckBoxPreference;
import androidx.preference.Preference;
import androidx.preference.PreferenceFragmentCompat;


public class MySettingsActivity extends AppCompatActivity {


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);


        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.settings_container, new MySettingsFragment())
                .commit();
    }


    public static class MySettingsFragment extends PreferenceFragmentCompat {


        @Override
        public void onCreatePreferences(Bundle savedInstanceState, String rootKey) {
            setPreferencesFromResource(R.xml.preferences, rootKey);


            CheckBoxPreference colorPref = findPreference("background_red");
            if (colorPref != null) {
                colorPref.setOnPreferenceChangeListener(new Preference.OnPreferenceChangeListener() {
                    @Override
                    public boolean onPreferenceChange(Preference preference, Object newValue) {
                        boolean isChecked = (Boolean) newValue;
                        Context ctx = requireActivity().getApplicationContext();
                        SharedPreferences prefs = ctx.getSharedPreferences("MyColorPrefs", Context.MODE_PRIVATE);
                        prefs.edit().putBoolean("background_red", isChecked).apply();
                        return true; // trả về true để lưu giá trị mới vào Preference framework
                    }
                });
            }
        }
    }
}