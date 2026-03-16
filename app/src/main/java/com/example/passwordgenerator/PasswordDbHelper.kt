package com.example.passwordgenerator

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

data class PasswordRecord(
    val id: Long,
    val nombre: String,
    val contrasena: String
)

class PasswordDbHelper(context: Context) : SQLiteOpenHelper(
    context,
    DATABASE_NAME,
    null,
    DATABASE_VERSION
) {
    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(
            """
            CREATE TABLE $TABLE_PASSWORD (
                $COLUMN_ID INTEGER PRIMARY KEY AUTOINCREMENT,
                $COLUMN_NOMBRE TEXT NOT NULL,
                $COLUMN_CONTRASENA TEXT NOT NULL
            )
            """.trimIndent()
        )
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_PASSWORD")
        onCreate(db)
    }

    fun insertPassword(nombre: String, contrasena: String): Long {
        val db = writableDatabase
        val values = ContentValues().apply {
            put(COLUMN_NOMBRE, nombre)
            put(COLUMN_CONTRASENA, contrasena)
        }
        return db.insert(TABLE_PASSWORD, null, values)
    }

    fun getAllPasswords(): List<PasswordRecord> {
        val db = readableDatabase
        val projection = arrayOf(COLUMN_ID, COLUMN_NOMBRE, COLUMN_CONTRASENA)

        val records = mutableListOf<PasswordRecord>()
        db.query(
            TABLE_PASSWORD,
            projection,
            null,
            null,
            null,
            null,
            "$COLUMN_ID DESC"
        ).use { cursor ->
            val idIdx = cursor.getColumnIndexOrThrow(COLUMN_ID)
            val nombreIdx = cursor.getColumnIndexOrThrow(COLUMN_NOMBRE)
            val contrasenaIdx = cursor.getColumnIndexOrThrow(COLUMN_CONTRASENA)

            while (cursor.moveToNext()) {
                records.add(
                    PasswordRecord(
                        id = cursor.getLong(idIdx),
                        nombre = cursor.getString(nombreIdx),
                        contrasena = cursor.getString(contrasenaIdx)
                    )
                )
            }
        }
        return records
    }

    fun deletePasswordById(id: Long): Int {
        val db = writableDatabase
        return db.delete(
            TABLE_PASSWORD,
            "$COLUMN_ID = ?",
            arrayOf(id.toString())
        )
    }

    companion object {
        private const val DATABASE_NAME = "password_generator.db"
        private const val DATABASE_VERSION = 1
        private const val TABLE_PASSWORD = "password"
        private const val COLUMN_ID = "id"
        private const val COLUMN_NOMBRE = "nombre"
        private const val COLUMN_CONTRASENA = "contraseña"
    }
}
