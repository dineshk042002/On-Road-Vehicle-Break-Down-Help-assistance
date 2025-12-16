package com.example.myapplication;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class otherdbmanager extends SQLiteOpenHelper {
    private static final String dbname = "otherdbmanger.db";

    public otherdbmanager(@Nullable Context context) {
        super(context, dbname, null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase sqLiteDatabase) {
        String qry = "create table if not exists otherdetails ( id integer primary key autoincrement, name text, contact text, email text, address text, country text)";
        sqLiteDatabase.execSQL(qry);
    }

    @Override
    public void onUpgrade(SQLiteDatabase sqLiteDatabase, int i, int i1) {
        String qry = "DROP TABLE IF EXISTS otherdetails";
        sqLiteDatabase.execSQL(qry);
        onCreate(sqLiteDatabase);
    }

    public String addRecord(String name, String contact, String email, String address, String country) {
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues cv = new ContentValues();
        cv.put("name", name);
        cv.put("contact", contact);
        cv.put("email", email);
        cv.put("address", address);
        cv.put("country", country);

        long res = db.insert("otherdetails", null, cv);

        if (res == -1)
            return "Failed";
        else
            return "Successfully inserted";
    }

    public Cursor readAllData() {
        SQLiteDatabase db = this.getReadableDatabase();
        String qry = "select * from otherdetails order by id desc";
        return db.rawQuery(qry, null);
    }
}
