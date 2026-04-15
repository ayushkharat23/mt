package com.example.a5c1;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseStudent extends SQLiteOpenHelper {
    public static final String DB_NAME = "studentInfo.db";

    public DatabaseStudent(Context context)
    {
        super(context,DB_NAME,null,1);
    }
    public void onCreate(SQLiteDatabase db)
    {
        db.execSQL("CREATE TABLE Student (Rno INT ,Name TEXT);");
    }
    public void onUpgrade(SQLiteDatabase db,int oldVersion,int newVersion)
    {
        db.execSQL("DROP TABLE IF EXISTS Student");
        onCreate(db);
    }
    public boolean insertData(int rno,String name)
    {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("Rno",rno);
        cv.put("Name",name);

        db.insert("Student",null,cv);
        return true;
    }
    public Cursor getAllData()
    {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor res = db.rawQuery("SELECT * FROM Student",null);

        return res;
    }
    public boolean updateData(String rno,String name)
    {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();

        cv.put("Name",name);

        db.update("Student",cv,"Rno=?",new String[]{rno});
        return true;
    }
    public Integer deleteData(String rno)
    {
        SQLiteDatabase db = this.getWritableDatabase();

        return db.delete("Student","Rno=?",new String[]{rno});
    }
}
