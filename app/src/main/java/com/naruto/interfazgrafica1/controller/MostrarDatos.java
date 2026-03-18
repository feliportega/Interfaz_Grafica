package com.naruto.interfazgrafica1.controller;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.naruto.interfazgrafica1.R;
import com.naruto.interfazgrafica1.model.ManagerBd;
import com.naruto.interfazgrafica1.model.Tematica;

public class MostrarDatos extends AppCompatActivity {

    ListView lwDatos;
    ManagerBd managerBd;
    ArrayAdapter<Tematica> adapter;
    Button btnEliminar;
    Tematica seleccionada;




    private void mostrarDialogoEliminar(Tematica tematica){

        new android.app.AlertDialog.Builder(this)
                .setTitle("Eliminar")
                .setMessage("¿Seguro que deseas eliminar este registro?")
                .setPositiveButton("Sí", (dialog, which) -> {

                    int res = managerBd.eliminarTematica(tematica.getCod());

                    if(res > 0){
                        adapter.remove(tematica);
                        adapter.notifyDataSetChanged();
                        android.widget.Toast.makeText(this, "Eliminado", android.widget.Toast.LENGTH_SHORT).show();
                    } else {
                        android.widget.Toast.makeText(this, "Error al eliminar", android.widget.Toast.LENGTH_SHORT).show();
                    }

                })
                .setNegativeButton("No", null)
                .show();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_mostrar_datos);

        btnEliminar = findViewById(R.id.btnEliminar);
        lwDatos = findViewById(R.id.lwDatos);
        managerBd = new ManagerBd(MostrarDatos.this);


        btnEliminar.setOnClickListener(v -> {
            if(seleccionada != null){
                mostrarDialogoEliminar(seleccionada);
            }
        });

        adapter = new ArrayAdapter<>(MostrarDatos.this, android.R.layout.simple_list_item_1, managerBd.listardatos());
        //AQUI LE PASO EL ADAPTER AL LISTVIEW PARA VISUALIZAR LOS DATOS CONSULTADOS DE LA BASE DE DATOD
        lwDatos.setAdapter(adapter);
        lwDatos.setOnItemClickListener((parent, view, position, id) -> {
            seleccionada = adapter.getItem(position);
        });    }
}