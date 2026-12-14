package com.example.hostelhub.data;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.example.hostelhub.models.Complaint;

import java.util.ArrayList;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "hostelhub.db";
    private static final int DATABASE_VERSION = 1;

    public static final String TABLE_COMPLAINTS = "complaints";
    public static final String COLUMN_ID = "id";
    public static final String COLUMN_TITLE = "title";
    public static final String COLUMN_DESC = "description";
    public static final String COLUMN_CATEGORY = "category";
    public static final String COLUMN_DATE = "date";
    public static final String COLUMN_STATUS = "status";
    public static final String COLUMN_PRIORITY = "priority";
    public static final String COLUMN_STUDENT_NAME = "student_name";
    public static final String COLUMN_ROOM_NO = "room_no";
    public static final String COLUMN_IS_SYNCED = "is_synced";

    private static final String CREATE_TABLE_COMPLAINTS = "CREATE TABLE " + TABLE_COMPLAINTS + " ("
            + COLUMN_ID + " INTEGER PRIMARY KEY, "
            + COLUMN_TITLE + " TEXT, "
            + COLUMN_DESC + " TEXT, "
            + COLUMN_CATEGORY + " TEXT, "
            + COLUMN_DATE + " TEXT, "
            + COLUMN_STATUS + " TEXT, "
            + COLUMN_PRIORITY + " TEXT, "
            + COLUMN_STUDENT_NAME + " TEXT, "
            + COLUMN_ROOM_NO + " TEXT, "
            + COLUMN_IS_SYNCED + " INTEGER DEFAULT 0);";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(CREATE_TABLE_COMPLAINTS);
        seedInitialComplaints(db);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_COMPLAINTS);
        onCreate(db);
    }

    private void seedInitialComplaints(SQLiteDatabase db) {
        insertInitialComplaint(db, 101, "Air Conditioner Not Cooling", "The split AC unit in Room B-302 is blowing warm air since yesterday afternoon.", "Electrical / Maintenance", "2025-05-10", "Pending", "High", "Alex Johnson", "B-302", 1);
        insertInitialComplaint(db, 102, "Leaking Bathroom Faucet", "Water leaking continuously from the washbasin tap causing water wastage.", "Plumbing", "2025-05-08", "In Progress", "Medium", "Alex Johnson", "B-302", 1);
        insertInitialComplaint(db, 103, "Wi-Fi Connection Dropping", "Frequent disconnections on 3rd floor Block B Wi-Fi router during study hours.", "Internet / IT", "2025-05-05", "Resolved", "Low", "Alex Johnson", "B-302", 1);
        insertInitialComplaint(db, 104, "Study Table Chair Broken", "One leg of the wooden study table chair is loose and unstable.", "Furniture", "2025-05-02", "Resolved", "Low", "Alex Johnson", "B-302", 1);
    }

    private void insertInitialComplaint(SQLiteDatabase db, int id, String title, String desc, String category, String date, String status, String priority, String studentName, String roomNo, int isSynced) {
        ContentValues values = new ContentValues();
        values.put(COLUMN_ID, id);
        values.put(COLUMN_TITLE, title);
        values.put(COLUMN_DESC, desc);
        values.put(COLUMN_CATEGORY, category);
        values.put(COLUMN_DATE, date);
        values.put(COLUMN_STATUS, status);
        values.put(COLUMN_PRIORITY, priority);
        values.put(COLUMN_STUDENT_NAME, studentName);
        values.put(COLUMN_ROOM_NO, roomNo);
        values.put(COLUMN_IS_SYNCED, isSynced);
        db.insert(TABLE_COMPLAINTS, null, values);
    }

    public long insertComplaint(Complaint complaint, boolean isSynced) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_ID, complaint.getId());
        values.put(COLUMN_TITLE, complaint.getTitle());
        values.put(COLUMN_DESC, complaint.getDescription());
        values.put(COLUMN_CATEGORY, complaint.getCategory());
        values.put(COLUMN_DATE, complaint.getDate());
        values.put(COLUMN_STATUS, complaint.getStatus());
        values.put(COLUMN_PRIORITY, complaint.getPriority());
        values.put(COLUMN_STUDENT_NAME, complaint.getStudentName());
        values.put(COLUMN_ROOM_NO, complaint.getRoomNo());
        values.put(COLUMN_IS_SYNCED, isSynced ? 1 : 0);

        return db.insertWithOnConflict(TABLE_COMPLAINTS, null, values, SQLiteDatabase.CONFLICT_REPLACE);
    }

    public int updateComplaint(Complaint complaint) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_TITLE, complaint.getTitle());
        values.put(COLUMN_DESC, complaint.getDescription());
        values.put(COLUMN_CATEGORY, complaint.getCategory());
        values.put(COLUMN_DATE, complaint.getDate());
        values.put(COLUMN_STATUS, complaint.getStatus());
        values.put(COLUMN_PRIORITY, complaint.getPriority());
        values.put(COLUMN_STUDENT_NAME, complaint.getStudentName());
        values.put(COLUMN_ROOM_NO, complaint.getRoomNo());
        values.put(COLUMN_IS_SYNCED, 0); // Unsynced on edit until network sync

        return db.update(TABLE_COMPLAINTS, values, COLUMN_ID + " = ?", new String[]{String.valueOf(complaint.getId())});
    }

    public int deleteComplaint(int complaintId) {
        SQLiteDatabase db = this.getWritableDatabase();
        return db.delete(TABLE_COMPLAINTS, COLUMN_ID + " = ?", new String[]{String.valueOf(complaintId)});
    }

    public void markSynced(int complaintId) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_IS_SYNCED, 1);
        db.update(TABLE_COMPLAINTS, values, COLUMN_ID + " = ?", new String[]{String.valueOf(complaintId)});
    }

    public ArrayList<Complaint> getAllComplaints() {
        ArrayList<Complaint> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_COMPLAINTS + " ORDER BY " + COLUMN_ID + " DESC", null);

        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID));
                String title = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TITLE));
                String desc = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DESC));
                String category = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_CATEGORY));
                String date = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DATE));
                String status = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_STATUS));
                String priority = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_PRIORITY));
                String studentName = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_STUDENT_NAME));
                String roomNo = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_ROOM_NO));

                list.add(new Complaint(id, title, desc, category, date, status, priority, studentName, roomNo));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return list;
    }

    public ArrayList<Complaint> getUnsyncedComplaints() {
        ArrayList<Complaint> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_COMPLAINTS + " WHERE " + COLUMN_IS_SYNCED + " = 0", null);

        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID));
                String title = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TITLE));
                String desc = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DESC));
                String category = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_CATEGORY));
                String date = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DATE));
                String status = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_STATUS));
                String priority = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_PRIORITY));
                String studentName = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_STUDENT_NAME));
                String roomNo = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_ROOM_NO));

                list.add(new Complaint(id, title, desc, category, date, status, priority, studentName, roomNo));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return list;
    }
}
