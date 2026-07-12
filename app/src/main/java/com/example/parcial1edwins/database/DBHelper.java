package com.example.parcial1edwins.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

import com.example.parcial1edwins.models.Item;

import java.util.ArrayList;

public class DBHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "universidad.db";
    private static final int DATABASE_VERSION = 3;

    public DBHelper(@Nullable Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        String query =
                "CREATE TABLE items (" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                        "nombre TEXT," +
                        "apellido TEXT," +
                        "cip TEXT," +
                        "cargo TEXT," +
                        "edificio TEXT," +
                        "dia TEXT," +
                        "hora TEXT," +
                        "descripcion TEXT," +
                        "foto1 TEXT," +
                        "foto2 TEXT," +
                        "foto3 TEXT," +
                        "foto4 TEXT" +
                        ")";

        db.execSQL(query);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS items");
        onCreate(db);
    }

    // =========================
    // CREATE
    // =========================
    public long insertarItems(
            String nombre,
            String apellido,
            String cip,
            String cargo,
            String edificio,
            String dia,
            String hora,
            String descripcion,
            String foto1,
            String foto2,
            String foto3,
            String foto4
    ) {

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();

        values.put("nombre", nombre);
        values.put("apellido", apellido);
        values.put("cip", cip);
        values.put("cargo", cargo);
        values.put("edificio", edificio);
        values.put("dia", dia);
        values.put("hora", hora);
        values.put("descripcion", descripcion);
        values.put("foto1", foto1);
        values.put("foto2", foto2);
        values.put("foto3", foto3);
        values.put("foto4", foto4);

        long result = db.insert("items", null, values);

        db.close();

        return result;
    }

    // =========================
    // READ
    // =========================
    public ArrayList<Item> obtenerItems() {

        ArrayList<Item> lista = new ArrayList<>();

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery("SELECT * FROM items", null);

        if (cursor.moveToFirst()) {

            do {

                Item item = new Item(
                        cursor.getInt(0),
                        cursor.getString(1),
                        cursor.getString(2),
                        cursor.getString(3),
                        cursor.getString(4),
                        cursor.getString(5),
                        cursor.getString(6),
                        cursor.getString(7),
                        cursor.getString(8),
                        cursor.getString(9),
                        cursor.getString(10),
                        cursor.getString(11),
                        cursor.getString(12)
                );

                lista.add(item);

            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();

        return lista;
    }

    // =========================
    // UPDATE
    // =========================
    public int actualizarItem(
            int id,
            String nombre,
            String apellido,
            String cip,
            String cargo,
            String edificio,
            String dia,
            String hora,
            String descripcion,
            String foto1,
            String foto2,
            String foto3,
            String foto4
    ) {

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();

        values.put("nombre", nombre);
        values.put("apellido", apellido);
        values.put("cip", cip);
        values.put("cargo", cargo);
        values.put("edificio", edificio);
        values.put("dia", dia);
        values.put("hora", hora);
        values.put("descripcion", descripcion);
        values.put("foto1", foto1);
        values.put("foto2", foto2);
        values.put("foto3", foto3);
        values.put("foto4", foto4);

        int result = db.update(
                "items",
                values,
                "id=?",
                new String[]{String.valueOf(id)}
        );

        db.close();

        return result;
    }

    // =========================
    // DELETE
    // =========================
    public int eliminarItem(int id) {

        SQLiteDatabase db = this.getWritableDatabase();

        int result = db.delete(
                "items",
                "id=?",
                new String[]{String.valueOf(id)}
        );

        db.close();

        return result;
    }
}