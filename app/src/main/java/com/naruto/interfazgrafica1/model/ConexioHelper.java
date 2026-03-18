package com.naruto.interfazgrafica1.model;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import org.jspecify.annotations.Nullable;

public class ConexioHelper extends SQLiteOpenHelper {
    public ConexioHelper(@Nullable Context context){
        super(context, Constantes.NAME_DATABASE, null, Constantes.VERSION_BD);
    }
    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(Constantes.TABLAREGISTRO);
    }

    //@Override
    //public void onUpgrade(SQLiteDatabase sqLiteDatabase, int i, int i1) {

   // }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS RegistroPracticas");
        onCreate(db);
    }

}
