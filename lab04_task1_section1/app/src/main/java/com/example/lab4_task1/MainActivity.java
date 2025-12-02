package com.example.lab4_task1;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // Khai báo các biến UI components
    EditText edtUsername, edtPassword;
    CheckBox ckbRememberMe;
    Button btnLogin;

    // Khai báo SharedPreferences để lưu trữ dữ liệu
    SharedPreferences sharedPreferences;

    // Tên file SharedPreferences
    private static final String PREF_NAME = "LoginPrefs";

    // Các key để lưu và lấy dữ liệu
    private static final String KEY_USERNAME = "username";
    private static final String KEY_PASSWORD = "password";
    private static final String KEY_REMEMBER = "remember";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Khởi tạo các UI components - phải gọi sau setContentView()
        edtUsername = findViewById(R.id.edtUsername);
        edtPassword = findViewById(R.id.edtPassword);
        ckbRememberMe = findViewById(R.id.ckbSaveifor);
        btnLogin = findViewById(R.id.btnAccept);

        // Khởi tạo SharedPreferences với MODE_PRIVATE (chỉ app này truy cập được)
        sharedPreferences = getSharedPreferences(PREF_NAME, MODE_PRIVATE);

        // Load dữ liệu đã lưu (nếu có)
        loadSavedPreferences();

        // Xử lý sự kiện click button Login
        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handleLogin();
            }
        });
    }

    /**
     * Phương thức load dữ liệu đã lưu từ SharedPreferences
     * Được gọi khi mở app để tự động điền thông tin nếu user đã tick Remember Me
     */
    private void loadSavedPreferences() {
        // Lấy giá trị remember, mặc định là false nếu chưa có
        boolean isRemembered = sharedPreferences.getBoolean(KEY_REMEMBER, false);

        // Nếu user đã tick Remember Me trước đó
        if (isRemembered) {
            // Lấy username đã lưu, mặc định là chuỗi rỗng nếu chưa có
            String savedUsername = sharedPreferences.getString(KEY_USERNAME, "");
            // Lấy password đã lưu, mặc định là chuỗi rỗng nếu chưa có
            String savedPassword = sharedPreferences.getString(KEY_PASSWORD, "");

            // Điền thông tin vào các EditText
            edtUsername.setText(savedUsername);
            edtPassword.setText(savedPassword);

            // Tick vào checkbox Remember Me
            ckbRememberMe.setChecked(true);
        }
    }

    /**
     * Phương thức xử lý đăng nhập
     * Kiểm tra thông tin và lưu vào SharedPreferences nếu cần
     */
    private void handleLogin() {
        // Lấy giá trị từ các EditText
        String username = edtUsername.getText().toString().trim();
        String password = edtPassword.getText().toString().trim();
        boolean isRememberChecked = ckbRememberMe.isChecked();

        // Kiểm tra validation: username và password không được để trống
        if (username.isEmpty()) {
            Toast.makeText(this, "Please enter username", Toast.LENGTH_SHORT).show();
            edtUsername.requestFocus();
            return;
        }

        if (password.isEmpty()) {
            Toast.makeText(this, "Please enter password", Toast.LENGTH_SHORT).show();
            edtPassword.requestFocus();
            return;
        }

        // Kiểm tra đăng nhập (demo: username="admin", password="123456")
        // Trong thực tế, nên kiểm tra với database hoặc API
        if (username.equals("admin") && password.equals("123456")) {

            // Lưu hoặc xóa thông tin dựa vào checkbox Remember Me
            savePreferences(username, password, isRememberChecked);

            // Thông báo đăng nhập thành công
            Toast.makeText(this, "Login successful!", Toast.LENGTH_SHORT).show();

            // TODO: Chuyển sang màn hình chính của app
            // Intent intent = new Intent(MainActivity.this, HomeActivity.class);
            // startActivity(intent);
            // finish();

        } else {
            // Thông báo đăng nhập thất bại
            Toast.makeText(this, "Invalid username or password!", Toast.LENGTH_SHORT).show();
        }
    }

    /**
     * Phương thức lưu hoặc xóa thông tin đăng nhập vào SharedPreferences
     * @param username - tên đăng nhập
     * @param password - mật khẩu
     * @param shouldRemember - có lưu thông tin hay không
     */
    private void savePreferences(String username, String password, boolean shouldRemember) {
        // Tạo Editor để chỉnh sửa SharedPreferences
        SharedPreferences.Editor editor = sharedPreferences.edit();

        if (shouldRemember) {
            // Nếu user tick Remember Me, lưu thông tin
            editor.putString(KEY_USERNAME, username);
            editor.putString(KEY_PASSWORD, password);
            editor.putBoolean(KEY_REMEMBER, true);

            Toast.makeText(this, "Login info saved!", Toast.LENGTH_SHORT).show();
        } else {
            // Nếu user không tick Remember Me, xóa thông tin đã lưu
            editor.remove(KEY_USERNAME);
            editor.remove(KEY_PASSWORD);
            editor.putBoolean(KEY_REMEMBER, false);

            Toast.makeText(this, "Login info cleared!", Toast.LENGTH_SHORT).show();
        }

        // Lưu thay đổi vào SharedPreferences
        // commit() - đồng bộ, trả về boolean
        // apply() - bất đồng bộ, không trả về giá trị (khuyến nghị dùng)
        editor.apply();
    }

    /**
     * Phương thức xóa tất cả dữ liệu trong SharedPreferences
     * Có thể thêm button Clear để test
     */
    private void clearPreferences() {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.clear(); // Xóa tất cả dữ liệu
        editor.apply();

        // Reset UI
        edtUsername.setText("");
        edtPassword.setText("");
        ckbRememberMe.setChecked(false);

        Toast.makeText(this, "All data cleared!", Toast.LENGTH_SHORT).show();
    }
}