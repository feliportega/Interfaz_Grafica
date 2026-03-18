package com.naruto.interfazgrafica1.controller;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.naruto.interfazgrafica1.R;
import com.naruto.interfazgrafica1.model.ConexioHelper;
import com.naruto.interfazgrafica1.model.ManagerBd;
import com.naruto.interfazgrafica1.model.Tematica;

public class MainActivity extends AppCompatActivity {

    ManagerBd managerBd;
    EditText edtFecha, edtResul, edtEstudiante;
    Spinner spLab;
    Button btnSubir, btnVer;
    Tematica tematica;

    String fecha;
    String resultado;
    String estudiante;
    String laboratorio;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        edtFecha = findViewById(R.id.edtFecha);
        edtResul = findViewById(R.id.edtResul);
        edtEstudiante = findViewById(R.id.edtEstudiante);
        spLab = findViewById(R.id.spLab);
        btnSubir = findViewById(R.id.btnSubir);
        btnVer = findViewById(R.id.btnVer);

        btnSubir.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String fecha = edtFecha.getText().toString();
                String resultado = edtResul.getText().toString();
                String estudiante = edtEstudiante.getText().toString();
                String laboratorio = spLab.getSelectedItem().toString();

                tematica = new Tematica(fecha,resultado,estudiante,laboratorio);


                managerBd = new ManagerBd(MainActivity.this);
                long resul = managerBd.insertTematica(tematica); // llamo el metodo para insertar datos
                if(resul < 0){
                    Toast.makeText(MainActivity.this, "Problema Al Insertar", Toast.LENGTH_SHORT).show();
                }
                else {
                    Toast.makeText(MainActivity.this, "Datos insertados", Toast.LENGTH_SHORT).show();
                }
            }
        });
        btnVer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent irM = new Intent(MainActivity.this, MostrarDatos.class);
                startActivity(irM);
            }
        });

    }
}