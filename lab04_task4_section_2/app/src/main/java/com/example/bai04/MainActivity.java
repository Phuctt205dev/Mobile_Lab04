package com.example.bai04;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.*;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    EditText edtMaLop, edtTenLop, edtSiSo;
    Button btnThem, btnCapNhat, btnXoa;
    ListView listView;

    DataBaseHelper dataBaseHelper;
    ArrayList<Classes> dsLop = new ArrayList<>();
    ClassAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        edtMaLop = findViewById(R.id.edtMaLop);
        edtTenLop = findViewById(R.id.edtTenLop);
        edtSiSo = findViewById(R.id.edtSiSo);

        btnThem = findViewById(R.id.btnThem);
        btnCapNhat = findViewById(R.id.btnCapNhat);
        btnXoa = findViewById(R.id.btnXoa);

        listView = findViewById(R.id.listViewLop);

        dataBaseHelper = new DataBaseHelper(this);

        adapter = new ClassAdapter(this, dsLop);
        listView.setAdapter(adapter);

        btnThem.setOnClickListener(v -> themLop());
        btnCapNhat.setOnClickListener(v -> capNhatLop());
        btnXoa.setOnClickListener(v -> xoaLop());

        listView.setOnItemClickListener((parent, view, position, id) -> {
            Classes lop = dsLop.get(position);
            edtMaLop.setText(lop.maLop);
            edtTenLop.setText(lop.tenLop);
            edtSiSo.setText(String.valueOf(lop.siSo));
        });

        loadData();
    }

    private void themLop() {
        try {
            SQLiteDatabase db = dataBaseHelper.getWritableDatabase();
            db.execSQL("INSERT INTO LopHoc VALUES (?, ?, ?)",
                    new Object[]{
                            edtMaLop.getText().toString(),
                            edtTenLop.getText().toString(),
                            Integer.parseInt(edtSiSo.getText().toString())
                    });

            Toast.makeText(this, "Added successfully!", Toast.LENGTH_SHORT).show();
            loadData();

        } catch (Exception e) {
            Toast.makeText(this, "This class ID is existing", Toast.LENGTH_SHORT).show();
        }
    }

    private void capNhatLop() {
        SQLiteDatabase db = dataBaseHelper.getWritableDatabase();
        db.execSQL("UPDATE LopHoc SET tenLop=?, siSo=? WHERE maLop=?",
                new Object[]{
                        edtTenLop.getText().toString(),
                        Integer.parseInt(edtSiSo.getText().toString()),
                        edtMaLop.getText().toString()
                });

        Toast.makeText(this, "Updated!", Toast.LENGTH_SHORT).show();
        loadData();
    }

    private void xoaLop() {
        SQLiteDatabase db = dataBaseHelper.getWritableDatabase();
        db.execSQL("DELETE FROM LopHoc WHERE maLop=?",
                new Object[]{edtMaLop.getText().toString()});

        Toast.makeText(this, "Deleted!", Toast.LENGTH_SHORT).show();
        loadData();
    }

    private void loadData() {
        dsLop.clear();

        SQLiteDatabase db = dataBaseHelper.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT * FROM LopHoc", null);

        if (c.moveToFirst()) {
            do {
                dsLop.add(new Classes(
                        c.getString(0),
                        c.getString(1),
                        c.getInt(2)
                ));
            } while (c.moveToNext());
        }

        c.close();
        adapter.notifyDataSetChanged();
    }
}
