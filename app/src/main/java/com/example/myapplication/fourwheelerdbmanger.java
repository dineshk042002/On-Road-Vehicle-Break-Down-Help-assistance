package com.example.myapplication;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class fourwheelerdbmanger extends SQLiteOpenHelper {
    private static final String dbname = "dbfourwheelerdetails.db";

    public fourwheelerdbmanger(Context context) {
        super(context, dbname, null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase sqLiteDatabase) {
        String qry = "create table tbl_contact (id integer primary key autoincrement, name text, contact text, email text, address text, country text, otp text)";
        sqLiteDatabase.execSQL(qry);
    }

    @Override
    public void onUpgrade(SQLiteDatabase sqLiteDatabase, int i, int i1) {
        String qry = "DROP TABLE IF EXISTS tbl_contact";
        sqLiteDatabase.execSQL(qry);
        onCreate(sqLiteDatabase);
    }

    public String addrecord(String name, String contact, String email, String address, String country, String otp) {
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues cv = new ContentValues();
        cv.put("name", name);
        cv.put("contact", contact);
        cv.put("email", email);
        cv.put("address", address);
        cv.put("country", country);
        cv.put("otp", otp);

        long res = db.insert("tbl_contact", null, cv);

        if (res == -1)
            return "Failed";
        else
            return "Successfully inserted";
    }

    public Cursor readalldata() {
        SQLiteDatabase db = this.getWritableDatabase();
        String qry = "select * from tbl_contact order by id desc";
        Cursor cursor = db.rawQuery(qry, null);
        return cursor;
    }
}
