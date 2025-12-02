package com.example.bai04;

import android.os.Bundle;
import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {

    UserDataBase userDataBase;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        EditText edtUser = findViewById(R.id.edtUser);
        EditText edtPass = findViewById(R.id.edtPass);
        Button btnRegister = findViewById(R.id.btnRegister);

        userDataBase = new UserDataBase(this);

        btnRegister.setOnClickListener(v -> {
            String u = edtUser.getText().toString().trim();
            String p = edtPass.getText().toString().trim();

            if (u.isEmpty() || p.isEmpty()) {
                Toast.makeText(this, "Username or password is not allowed to be a blank!", Toast.LENGTH_SHORT).show();
                return;
            }

            String hash = MD5.hash(p);

            if (userDataBase.register(u, hash)) {
                Toast.makeText(this, "Login successfully!", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Username is existing!", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
