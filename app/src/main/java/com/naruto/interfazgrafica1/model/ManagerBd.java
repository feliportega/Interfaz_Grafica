package com.naruto.interfazgrafica1.model;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.content.ContentValues;
import android.database.Cursor;

import java.util.ArrayList;

public class ManagerBd {
    ConexioHelper conexioHelper;
    SQLiteDatabase db;

    public ManagerBd(Context context){
        conexioHelper = new ConexioHelper(context);
    }
    public void openBdWrite(){
        db = conexioHelper.getWritableDatabase();
    }
    public void openBdRead(){
        db = conexioHelper.getReadableDatabase();
    }

    public long insertTematica(Tematica tematica){
        openBdWrite();
        ContentValues datos = new ContentValues();
        datos.put("fecha",tematica.getFecha());
        datos.put("resultado",tematica.getResultado());
        datos.put("estudiante",tematica.getEstudiante());
        datos.put("laboratorio",tematica.getLaboratorio());
        long resul = db.insert("RegistroPracticas",null,datos);
        return resul;
    }
    public ArrayList <Tematica> listardatos(){
        openBdRead();
        ArrayList <Tematica> listatematica = new ArrayList<>();
        Cursor cursor = db.rawQuery("Select * From RegistroPracticas", null);
        if(cursor.moveToFirst()){
            do {
                Tematica tematica = new Tematica();
                tematica.setCod(cursor.getInt(0));
                tematica.setFecha(cursor.getString(1));
                tematica.setResultado(cursor.getString(2));
                tematica.setEstudiante(cursor.getString(3));
                tematica.setLaboratorio(cursor.getString(4));

                listatematica.add(tematica);
            }while (cursor.moveToNext());
        }
        return listatematica;
    }

    public int eliminarTematica(int cod){
        openBdWrite();
        return db.delete("RegistroPracticas", "cod=?", new String[]{String.valueOf(cod)});
    }

}
