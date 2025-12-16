package com.example.myapplication;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class DatabaseHelper1 extends SQLiteOpenHelper {
    public static final String databaseName = "mechanic.db";

    public DatabaseHelper1(@Nullable Context context) {
        super(context, "mechanic.db", null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase MyDatabase) {
        MyDatabase.execSQL("create Table if not exists mechanic(id INT PRIMARY KEY, email TEXT, password TEXT)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase MyDB, int i, int i1) {
        MyDB.execSQL("drop Table if exists mechanic");
    }

    public Boolean insertData(String email, String password) {
        SQLiteDatabase MyDatabase = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("email", email);
        contentValues.put("password", password);
        long result = MyDatabase.insert("mechanic", null, contentValues);
        return result != -1;
    }

    public Boolean checkEmail(String email) {
        SQLiteDatabase MyDatabase = this.getWritableDatabase();
        Cursor cursor = MyDatabase.rawQuery("Select * from mechanic where email = ?", new String[]{email});
        return cursor.getCount() > 0;
    }

    public Boolean checkEmailPassword(String email, String password) {
        SQLiteDatabase MyDatabase = this.getWritableDatabase();
        Cursor cursor = MyDatabase.rawQuery("Select * from mechanic where email = ? and password = ?", new String[]{email, password});
        return cursor.getCount() > 0;
    }

    // Add a method to retrieve user data by email
    public Cursor getUserDataByEmail(String email) {
        SQLiteDatabase MyDatabase = this.getReadableDatabase();
        String[] columns = {"email", "password"};
        String selection = "email=?";
        String[] selectionArgs = {email};
        return MyDatabase.query("mechanic", columns, selection, selectionArgs, null, null, null);
    }
}
