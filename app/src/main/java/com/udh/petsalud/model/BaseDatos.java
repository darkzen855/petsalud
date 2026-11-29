package com.udh.petsalud.model;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class BaseDatos extends SQLiteOpenHelper {

    public BaseDatos(Context context) {
        super(context, "petsalud.db", null, 4);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE mascotas ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "nombre TEXT NOT NULL, "
                + "especie TEXT NOT NULL, "
                + "raza TEXT NOT NULL, "
                + "sexo TEXT NOT NULL, "
                + "edad TEXT NOT NULL, "
                + "peso REAL NOT NULL)");

        db.execSQL("CREATE TABLE tratamientos ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "mascota_id INTEGER NOT NULL, "
                + "medicamento TEXT NOT NULL, "
                + "dosis TEXT NOT NULL, "
                + "frecuencia TEXT NOT NULL, "
                + "recordatorio INTEGER NOT NULL, "
                + "con_alimento INTEGER NOT NULL, "
                + "FOREIGN KEY (mascota_id) REFERENCES mascotas(id))");

        db.execSQL("CREATE TABLE usuarios ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "nombre TEXT NOT NULL, "
                + "correo TEXT NOT NULL UNIQUE, "
                + "clave TEXT NOT NULL)");

        db.execSQL("INSERT INTO usuarios (nombre, correo, clave) "
                + "VALUES ('Victor', 'demo@petsalud.com', '123456')");

        db.execSQL("CREATE TABLE registros_salud ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "mascota_id INTEGER NOT NULL, "
                + "tipo TEXT NOT NULL, "
                + "fecha TEXT NOT NULL, "
                + "detalle TEXT NOT NULL, "
                + "proxima_fecha TEXT NOT NULL, "
                + "FOREIGN KEY (mascota_id) REFERENCES mascotas(id))");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS registros_salud");
        db.execSQL("DROP TABLE IF EXISTS tratamientos");
        db.execSQL("DROP TABLE IF EXISTS mascotas");
        db.execSQL("DROP TABLE IF EXISTS usuarios");
        onCreate(db);
    }
}