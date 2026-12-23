package com.lab.studentrecords;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.List;


public class DatabaseHelper extends SQLiteOpenHelper {
    public static final String COL_DEPT = "department";
    public static final String COL_EMAIL = "email";
    public static final String COL_ID = "_id";
    public static final String COL_NAME = "name";
    public static final String COL_ROLL = "roll_number";
    private static final String DATABASE_NAME = "student_records.db";
    private static final int DATABASE_VERSION = 1;
    private static final String SQL_CREATE_TABLE = "CREATE TABLE students (_id INTEGER PRIMARY KEY AUTOINCREMENT, name TEXT NOT NULL, roll_number TEXT UNIQUE NOT NULL, department TEXT NOT NULL, email TEXT NOT NULL);";
    public static final String TABLE_STUDENTS = "students";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, (SQLiteDatabase.CursorFactory) null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(SQL_CREATE_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS students");
        onCreate(db);
    }

    public boolean isRollNumberExists(String rollNumber, long excludeId) {
        Cursor cursor;
        SQLiteDatabase db = getReadableDatabase();
        boolean exists = false;
        if (excludeId >= 0) {
            cursor = db.query(TABLE_STUDENTS, new String[]{COL_ID}, "roll_number = ? AND _id != ?", new String[]{rollNumber.trim(), String.valueOf(excludeId)}, null, null, null);
        } else {
            cursor = db.query(TABLE_STUDENTS, new String[]{COL_ID}, "roll_number = ?", new String[]{rollNumber.trim()}, null, null, null);
        }
        if (cursor != null && cursor.getCount() > 0) {
            exists = true;
        }
        if (cursor != null) {
            cursor.close();
        }
        return exists;
    }

    public long insertStudent(Student student) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_NAME, student.getName().trim());
        values.put(COL_ROLL, student.getRollNumber().trim().toUpperCase());
        values.put(COL_DEPT, student.getDepartment().trim());
        values.put(COL_EMAIL, student.getEmail().trim());
        return db.insert(TABLE_STUDENTS, null, values);
    }

    public List<Student> getAllStudents() {
        return searchStudents("");
    }

    public List<Student> searchStudents(String query) {
        Cursor cursor;
        List<Student> list = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        if (query == null || query.trim().isEmpty()) {
            cursor = db.query(TABLE_STUDENTS, null, null, null, null, null, "name ASC");
        } else {
            String wildcard = "%" + query.trim() + "%";
            String[] selectionArgs = {wildcard, wildcard};
            cursor = db.query(TABLE_STUDENTS, null, "name LIKE ? OR roll_number LIKE ?", selectionArgs, null, null, "name ASC");
        }
        if (cursor != null) {
            if (cursor.moveToFirst()) {
                int idCol = cursor.getColumnIndexOrThrow(COL_ID);
                int nameCol = cursor.getColumnIndexOrThrow(COL_NAME);
                int rollCol = cursor.getColumnIndexOrThrow(COL_ROLL);
                int deptCol = cursor.getColumnIndexOrThrow(COL_DEPT);
                int emailCol = cursor.getColumnIndexOrThrow(COL_EMAIL);
                do {
                    list.add(new Student(cursor.getLong(idCol), cursor.getString(nameCol), cursor.getString(rollCol), cursor.getString(deptCol), cursor.getString(emailCol)));
                } while (cursor.moveToNext());
            }
            cursor.close();
        }
        return list;
    }

    public int updateStudent(Student student) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_NAME, student.getName().trim());
        values.put(COL_ROLL, student.getRollNumber().trim().toUpperCase());
        values.put(COL_DEPT, student.getDepartment().trim());
        values.put(COL_EMAIL, student.getEmail().trim());
        return db.update(TABLE_STUDENTS, values, "_id = ?", new String[]{String.valueOf(student.getId())});
    }

    public int deleteStudent(long id) {
        SQLiteDatabase db = getWritableDatabase();
        return db.delete(TABLE_STUDENTS, "_id = ?", new String[]{String.valueOf(id)});
    }
}
