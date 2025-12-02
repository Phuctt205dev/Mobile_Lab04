package com.example.bai04;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

public class UserDataBase {

    DataBaseHelper dataBaseHelper;

    public UserDataBase(Context context) {
        dataBaseHelper = new DataBaseHelper(context);
    }

    public boolean register(String username, String passwordHash) {
        try {
            SQLiteDatabase db = dataBaseHelper.getWritableDatabase();
            db.execSQL("INSERT INTO Users(username,password) VALUES (?,?)",
                    new Object[]{username, passwordHash});
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean login(String username, String passwordHash) {
        SQLiteDatabase db = dataBaseHelper.getReadableDatabase();
        Cursor c = db.rawQuery(
                "SELECT * FROM Users WHERE username=? AND password=?",
                new String[]{username, passwordHash});

        boolean ok = c.getCount() > 0;
        c.close();
        return ok;
    }
}
