package com.example.e_commerce.db

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DatabaseHelper(context: Context) :
    SQLiteOpenHelper(context, "ecommerce.db", null, 1) {

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(
            "CREATE TABLE users (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "name TEXT, " +
                    "email TEXT UNIQUE, " +
                    "password TEXT)"
        )

        db.execSQL(
            "CREATE TABLE products (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "name TEXT, " +
                    "price REAL)"
        )

        // Insert sample products
        db.execSQL("INSERT INTO products (name, price) VALUES ('Laptop', 999.99)")
        db.execSQL("INSERT INTO products (name, price) VALUES ('Smartphone', 499.99)")
        db.execSQL("INSERT INTO products (name, price) VALUES ('Headphones', 39.99)")
        db.execSQL("INSERT INTO products (name, price) VALUES ('Laptop2', 123)")
        db.execSQL("INSERT INTO products (name, price) VALUES ('Smartphone2', 444.99)")
        db.execSQL("INSERT INTO products (name, price) VALUES ('Headphones2', 222.99)")
        db.execSQL("INSERT INTO products (name, price) VALUES ('Laptop3', 555.99)")
        db.execSQL("INSERT INTO products (name, price) VALUES ('Smartphone3', 111.99)")
        db.execSQL("INSERT INTO products (name, price) VALUES ('Headphones3', 5555.99)")
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS users")
        db.execSQL("DROP TABLE IF EXISTS products")
        onCreate(db)
    }

    fun registerUser(name: String, email: String, password: String): Boolean {
        val db = writableDatabase
        val values = ContentValues()
        values.put("name", name)
        values.put("email", email)
        values.put("password", password)
        val result = db.insert("users", null, values)
        return result != -1L
    }

    fun loginUser(email: String, password: String): Boolean {
        val db = readableDatabase
        val cursor = db.rawQuery(
            "SELECT * FROM users WHERE email=? AND password=?",
            arrayOf(email, password)
        )
        val exists = cursor.count > 0
        cursor.close()
        return exists
    }

    fun getProducts(): MutableList<String> {
        val list = mutableListOf<String>()
        val db = readableDatabase
        val cursor = db.rawQuery("SELECT * FROM products", null)

        while (cursor.moveToNext()) {
            list.add(cursor.getString(1) + " - $" + cursor.getDouble(2))
        }
        cursor.close()
        return list
    }
}
