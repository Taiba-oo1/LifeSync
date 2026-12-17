package com.example.lifesync;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "LifeSync.db";
    private static final int DATABASE_VERSION = 1;

    private static final String TABLE_ITEMS = "items";

    private static final String COL_ID = "id";
    private static final String COL_CATEGORY = "category";
    private static final String COL_TITLE = "title";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        String query = "CREATE TABLE " + TABLE_ITEMS + " (" +
                COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_CATEGORY + " TEXT, " +
                COL_TITLE + " TEXT)";

        db.execSQL(query);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_ITEMS);
        onCreate(db);
    }

    // Add new item
    public boolean addItem(String category, String title) {

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put(COL_CATEGORY, category);
        values.put(COL_TITLE, title);

        long result = db.insert(TABLE_ITEMS, null, values);

        return result != -1;
    }

    // Get all items of a category
    public ArrayList<String> getItems(String category) {

        ArrayList<String> items = new ArrayList<>();

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.query(
                TABLE_ITEMS,
                new String[]{COL_TITLE},
                COL_CATEGORY + "=?",
                new String[]{category},
                null,
                null,
                COL_ID + " DESC"
        );

        if (cursor.moveToFirst()) {
            do {
                items.add(cursor.getString(0));
            } while (cursor.moveToNext());
        }

        cursor.close();

        return items;
    }

    // Get IDs of items
    public ArrayList<Integer> getItemIds(String category) {

        ArrayList<Integer> ids = new ArrayList<>();

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.query(
                TABLE_ITEMS,
                new String[]{COL_ID},
                COL_CATEGORY + "=?",
                new String[]{category},
                null,
                null,
                COL_ID + " DESC"
        );

        if (cursor.moveToFirst()) {
            do {
                ids.add(cursor.getInt(0));
            } while (cursor.moveToNext());
        }

        cursor.close();

        return ids;
    }

    // Update item
    public boolean updateItem(int id, String newTitle) {

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put(COL_TITLE, newTitle);

        int result = db.update(
                TABLE_ITEMS,
                values,
                COL_ID + "=?",
                new String[]{String.valueOf(id)}
        );

        return result > 0;
    }

    // Delete item
    public boolean deleteItem(int id) {

        SQLiteDatabase db = this.getWritableDatabase();

        int result = db.delete(
                TABLE_ITEMS,
                COL_ID + "=?",
                new String[]{String.valueOf(id)}
        );

        return result > 0;
    }
}
