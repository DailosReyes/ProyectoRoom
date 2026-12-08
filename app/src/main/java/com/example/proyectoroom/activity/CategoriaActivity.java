package com.example.proyectoroom.activity;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import com.example.proyectoroom.R;
import com.example.proyectoroom.database.AppDatabase;
import com.example.proyectoroom.entity.Categoria;

public class CategoriaActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_formulario_simple);

        Toolbar barra = findViewById(R.id.barraSuperior);
        barra.setTitle("Agregar Categoría");
        setSupportActionBar(barra);
        if (getSupportActionBar() != null) getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        barra.setNavigationOnClickListener(v -> finish());

        EditText campoNombre = findViewById(R.id.campoTexto1);
        EditText campoDescripcion = findViewById(R.id.campoTexto2);
        Button btnGuardar = findViewById(R.id.btnGuardar);

        campoNombre.setHint("Nombre");
        campoDescripcion.setHint("Descripción");
        btnGuardar.setText("Guardar Categoría");

        btnGuardar.setOnClickListener(v -> {
            String nombre = campoNombre.getText().toString().trim();
            String descripcion = campoDescripcion.getText().toString().trim();
            if (nombre.isEmpty() || descripcion.isEmpty()) {
                Toast.makeText(this, "Rellena todos los campos", Toast.LENGTH_SHORT).show();
                return;
            }
            Categoria categoria = new Categoria();
            categoria.setNombre(nombre);
            categoria.setDescripcion(descripcion);
            AppDatabase.getInstance(this).daoCategoria().insertarCategoria(categoria);
            Toast.makeText(this, "Categoría guardada", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}