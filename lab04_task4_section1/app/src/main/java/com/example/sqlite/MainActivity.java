package com.example.sqlite;

import androidx.appcompat.app.AppCompatActivity;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.SimpleCursorAdapter;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    EditText edtMa, edtTen, edtSiSo;
    Button btnThem, btnSua, btnXoa;
    ListView listView;

    SQLiteDatabase db;
    String maDangChon = "";   // lưu mã lớp mà người dùng chọn

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // -------------------
        // 1. Ánh xạ view
        // -------------------
        edtMa = findViewById(R.id.edtMa);
        edtTen = findViewById(R.id.edtTen);
        edtSiSo = findViewById(R.id.edtSiSo);

        btnThem = findViewById(R.id.btnThem);
        btnSua = findViewById(R.id.btnSua);
        btnXoa = findViewById(R.id.btnXoa);

        listView = findViewById(R.id.listViewLop);

        // -------------------
        // 2. Tạo database
        // -------------------
        db = openOrCreateDatabase("QLLop.sqlite", MODE_PRIVATE, null);

        db.execSQL("CREATE TABLE IF NOT EXISTS Lop (" +
                "ma TEXT PRIMARY KEY, ten TEXT, siso INTEGER)");

        // Hiển thị dữ liệu lên listview
        loadData();

        // -------------------
        // 3. Xử lý nút Thêm
        // -------------------
        btnThem.setOnClickListener(v -> {
            String ma = edtMa.getText().toString();
            String ten = edtTen.getText().toString();
            String siSo = edtSiSo.getText().toString();

            if (ma.isEmpty() || ten.isEmpty() || siSo.isEmpty()) {
                Toast.makeText(this, "Nhập đầy đủ dữ liệu!", Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                db.execSQL("INSERT INTO Lop VALUES('" + ma + "', '" + ten + "', " + siSo + ")");
                Toast.makeText(this, "Đã thêm!", Toast.LENGTH_SHORT).show();
                loadData();
            } catch (Exception e) {
                Toast.makeText(this, "Mã lớp đã tồn tại!", Toast.LENGTH_SHORT).show();
            }
        });

        // -------------------
        // 4. Xử lý nút Cập nhật
        // -------------------
        btnSua.setOnClickListener(v -> {
            if (maDangChon.equals("")) {
                Toast.makeText(this, "Hãy chọn mục cần sửa!", Toast.LENGTH_SHORT).show();
                return;
            }

            String ten = edtTen.getText().toString();
            String siSo = edtSiSo.getText().toString();

            db.execSQL("UPDATE Lop SET ten='" + ten + "', siso=" + siSo +
                    " WHERE ma='" + maDangChon + "'");

            Toast.makeText(this, "Đã cập nhật!", Toast.LENGTH_SHORT).show();
            loadData();
        });

        // -------------------
        // 5. Xử lý nút Xóa
        // -------------------
        btnXoa.setOnClickListener(v -> {
            if (maDangChon.equals("")) {
                Toast.makeText(this, "Hãy chọn mục cần xóa!", Toast.LENGTH_SHORT).show();
                return;
            }

            db.execSQL("DELETE FROM Lop WHERE ma='" + maDangChon + "'");
            Toast.makeText(this, "Đã xóa!", Toast.LENGTH_SHORT).show();

            edtMa.setText("");
            edtTen.setText("");
            edtSiSo.setText("");
            maDangChon = "";

            loadData();
        });

        // -------------------
        // 6. Bắt sự kiện click ListView
        // -------------------
        listView.setOnItemClickListener((adapterView, view, i, l) -> {
            Cursor cursor = (Cursor) adapterView.getItemAtPosition(i);

            maDangChon = cursor.getString(1);  // cột 1 = ma
            edtMa.setText(cursor.getString(1));
            edtTen.setText(cursor.getString(2));
            edtSiSo.setText(cursor.getString(3));
        });
    }

    // ---------------------------------------------
    // HÀM LOAD DỮ LIỆU LÊN LISTVIEW
    // ---------------------------------------------
    private void loadData() {
        Cursor cursor = db.rawQuery("SELECT rowid AS _id, ma, ten, siso FROM Lop", null);

        SimpleCursorAdapter adapter = new SimpleCursorAdapter(
                this,
                R.layout.class_list_item,
                cursor,
                new String[]{"ma", "ten", "siso"},
                new int[]{R.id.tvMa, R.id.tvTen, R.id.tvSiSo},
                0);

        listView.setAdapter(adapter);
    }
}