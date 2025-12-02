package com.example.bai04;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DataBaseHelper extends SQLiteOpenHelper {

    public static final String DB_NAME = "ql_lop.db";
    public static final int DB_VERSION = 2; // Increment when changing schema

    public DataBaseHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        // Class table
        db.execSQL("CREATE TABLE LopHoc(" +
                "maLop TEXT PRIMARY KEY," +
                "tenLop TEXT," +
                "siSo INTEGER)");

        // Users table for authentication
        db.execSQL("CREATE TABLE Users(" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "username TEXT UNIQUE," +
                "password TEXT)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS LopHoc");
        db.execSQL("DROP TABLE IF EXISTS Users");
        onCreate(db);
    }
}
