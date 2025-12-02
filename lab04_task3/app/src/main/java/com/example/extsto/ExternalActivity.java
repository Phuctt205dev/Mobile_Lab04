package com.example.extsto;

import android.os.Bundle;
import android.os.Environment;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;

public class ExternalActivity extends AppCompatActivity {

    private static final String FILENAME = "external_data.txt";

    EditText etInput;
    Button btnSave, btnRead;
    TextView tvLoaded;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main_ext), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        etInput = findViewById(R.id.etInputExt);
        btnSave = findViewById(R.id.btnSaveExt);
        btnRead = findViewById(R.id.btnRead);
        tvLoaded = findViewById(R.id.tvLoadedExt);

        btnSave.setOnClickListener(v -> saveToExternal());
        btnRead.setOnClickListener(v -> loadFromExternal());
    }

    private File getExternalFile() {
        // Thư mục riêng của app trên external storage
        return new File(getExternalFilesDir(null), FILENAME);
    }

    private void saveToExternal() {
        String text = etInput.getText().toString().trim();
        if (text.isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập nội dung", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            File file = getExternalFile();
            FileOutputStream fos = new FileOutputStream(file);
            fos.write(text.getBytes());
            fos.close();

            Toast.makeText(this, "Saved to external: " + file.getAbsolutePath(), Toast.LENGTH_LONG).show();
            etInput.setText("");

        } catch (Exception e) {
            Toast.makeText(this, "Save failed: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }

    private void loadFromExternal() {
        try {
            File file = getExternalFile();
            if (!file.exists()) {
                Toast.makeText(this, "File chưa tồn tại", Toast.LENGTH_SHORT).show();
                return;
            }

            FileInputStream fis = new FileInputStream(file);
            StringBuilder sb = new StringBuilder();
            byte[] buffer = new byte[1024];
            int n;

            while ((n = fis.read(buffer)) != -1)
                sb.append(new String(buffer, 0, n));

            fis.close();

            tvLoaded.setText(sb.toString());

        } catch (Exception e) {
            Toast.makeText(this, "Load failed: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }
}