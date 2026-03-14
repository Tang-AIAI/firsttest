package com.example.firsttest

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DBHelper(context: Context) :
    SQLiteOpenHelper(context, "health.db", null, 1) {

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(
            "CREATE TABLE records (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "hospital TEXT," +
                    "cost TEXT)"
        )
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {}

    fun insertRecord(hospital: String, cost: String) {
        val db = writableDatabase
        val values = ContentValues()
        values.put("hospital", hospital)
        values.put("cost", cost)
        db.insert("records", null, values)
    }

    fun getRecords(): String {
        val db = readableDatabase
        val cursor = db.rawQuery("SELECT * FROM records", null)

        val result = StringBuilder()

        while (cursor.moveToNext()) {
            val hospital = cursor.getString(1)
            val cost = cursor.getString(2)
            result.append("$hospital - $cost\n")
        }

        cursor.close()
        return result.toString()
    }
}
