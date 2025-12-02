package com.example.intsto;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class MainActivity extends AppCompatActivity {

    private static final String FILENAME = "data.txt";

    private EditText etInput;
    private Button btnAdd;
    private Button btnUpdate;
    private TextView tvLoaded;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Insets (có sẵn)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Ánh xạ
        etInput = findViewById(R.id.etInput);
        btnAdd = findViewById(R.id.btnAdd);
        btnUpdate = findViewById(R.id.btnUpdate);
        tvLoaded = findViewById(R.id.tvLoaded);

        // NÚT ADD = APPEND
        btnAdd.setOnClickListener(v -> {
            String text = etInput.getText().toString();
            if (text.trim().isEmpty()) {
                Toast.makeText(MainActivity.this, "Vui lòng nhập nội dung trước khi lưu.", Toast.LENGTH_SHORT).show();
                return;
            }
            boolean ok = appendToInternalFile(text);
            if (ok) {
                Toast.makeText(MainActivity.this, "Đã thêm vào file!", Toast.LENGTH_SHORT).show();
                etInput.setText("");
            } else {
                Toast.makeText(MainActivity.this, "Lỗi khi ghi file.", Toast.LENGTH_SHORT).show();
            }
        });

        // NÚT UPDATE = LOAD FILE
        btnUpdate.setOnClickListener(v -> {
            String content = loadFromInternalFile();
            if (content != null) {
                tvLoaded.setText(content.isEmpty() ? "(File rỗng)" : content);
                Toast.makeText(MainActivity.this, "Đã load từ file!", Toast.LENGTH_SHORT).show();
            } else {
                tvLoaded.setText("(Chưa có nội dung)");
                Toast.makeText(MainActivity.this, "Không tìm thấy file.", Toast.LENGTH_SHORT).show();
            }
        });
    }

    // Ghi thêm (append)
    private boolean appendToInternalFile(String text) {
        FileOutputStream fos = null;
        try {
            fos = openFileOutput(FILENAME, MODE_APPEND);
            fos.write((text + "\n").getBytes()); // thêm xuống dòng
            fos.flush();
            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        } finally {
            if (fos != null) {
                try { fos.close(); } catch (IOException ignored) {}
            }
        }
    }

    // Load file
    private String loadFromInternalFile() {
        FileInputStream fis = null;
        try {
            fis = openFileInput(FILENAME);
            StringBuilder sb = new StringBuilder();
            byte[] buffer = new byte[1024];
            int n;
            while ((n = fis.read(buffer)) != -1) {
                sb.append(new String(buffer, 0, n));
            }
            return sb.toString();
        } catch (FileNotFoundException e) {
            return null;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        } finally {
            if (fis != null) {
                try { fis.close(); } catch (IOException ignored) {}
            }
        }
    }
}