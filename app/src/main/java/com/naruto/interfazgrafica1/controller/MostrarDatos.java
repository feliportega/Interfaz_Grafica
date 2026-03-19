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

    ListView lwDatos; // componente visual (UI) que actúa como un contenedor vertical para mostrar una lista de elementos


    ManagerBd managerBd; // Esta es la instancia de la clase controladora de base de datos, Se usa para ejecutar las operaciones CRUD (Crear, Leer, Actualizar, Borrar).


    ArrayAdapter<Tematica> adapter; // Es el intermediario. El ListView no sabe leer objetos Tematica directamente;
    // el adaptador toma esa lista de objetos y los "infla" en una vista sencilla para que el usuario los vea.


    Button btnEliminar;


    Tematica seleccionada;  // Una variable de tipo objeto que actúa como memoria temporal. Aquí guardamos el objeto que el usuario tocó en la lista.




    private void mostrarDialogoEliminar(Tematica tematica){

        new android.app.AlertDialog.Builder(this)
                .setTitle("Eliminar")
                .setMessage("¿Seguro que deseas eliminar este registro?")
                .setPositiveButton("Sí", (dialog, which) -> {

                    int res = managerBd.eliminarTematica(tematica.getCod()); /* Llama al metodo de tu base de datos pasando el código único (Cod) del objeto.
                    El resultado res suele indicar cuántas filas se borraron.*/

                    if(res > 0){
                        adapter.remove(tematica); // Elimina el objeto de la lista en memoria que tiene el adaptador.


                        adapter.notifyDataSetChanged(); // le dice al ListView: "Los datos cambiaron, por favor vuelve a dibujarte ahora mismo".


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

        adapter = new ArrayAdapter<>(MostrarDatos.this, android.R.layout.simple_list_item_1, managerBd.listardatos()); // trae toda la información de la DB, y se la entrega al adaptador
        //AQUI LE PASO EL ADAPTER AL LISTVIEW PARA VISUALIZAR LOS DATOS CONSULTADOS DE LA BASE DE DATOD


        lwDatos.setAdapter(adapter); // entregas formalmente el adaptador al ListView para que se llene de información.


        lwDatos.setOnItemClickListener((parent, view, position, id) -> {  // Establece un "escucha", Cada vez que tocas un elemento de la lista,
            // la variable seleccionada se actualiza con los datos de esa fila específica.


            seleccionada = adapter.getItem(position);
        });    }
}