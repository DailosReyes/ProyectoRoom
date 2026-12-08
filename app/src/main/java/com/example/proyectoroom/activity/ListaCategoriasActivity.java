package com.example.proyectoroom.activity;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.proyectoroom.R;
import com.example.proyectoroom.adapter.AdaptadorCategoria;
import com.example.proyectoroom.database.AppDatabase;
import com.example.proyectoroom.entity.Categoria;
import java.util.List;

public class ListaCategoriasActivity extends AppCompatActivity {
    private RecyclerView listaElementos;
    private AppDatabase baseDatos;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_lista_general);

        View mainView = findViewById(R.id.main);
        if (mainView != null) {
            ViewCompat.setOnApplyWindowInsetsListener(mainView, (v, insets) -> {
                Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
                return insets;
            });
        }

        baseDatos = AppDatabase.getInstance(this);
        Toolbar barra = findViewById(R.id.barraSuperior);
        barra.setTitle("Listado Categoría");
        setSupportActionBar(barra);
        if (getSupportActionBar() != null) getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        barra.setNavigationOnClickListener(v -> finish());

        listaElementos = findViewById(R.id.listaElementos);
        listaElementos.setLayoutManager(new LinearLayoutManager(this));

        findViewById(R.id.btnFlotanteAgregar).setOnClickListener(v ->
                startActivity(new Intent(this, CategoriaActivity.class)));
    }

    @Override
    protected void onResume() {
        super.onResume();
        cargarLista();
    }

    private void cargarLista() {
        List<Categoria> lista = baseDatos.daoCategoria().obtenerCategorias();
        listaElementos.setAdapter(new AdaptadorCategoria(lista, new AdaptadorCategoria.AccionesCategoria() {
            @Override
            public void alEditar(Categoria categoria) {
                mostrarDialogoEditar(categoria);
            }

            @Override
            public void alEliminar(Categoria categoria) {
                new AlertDialog.Builder(ListaCategoriasActivity.this)
                        .setTitle("Eliminar Categoría")
                        .setMessage("¿Eliminar '" + categoria.getNombre() + "'?")
                        .setPositiveButton("Eliminar", (dialogo, boton) -> {
                            baseDatos.daoCategoria().eliminarCategoria(categoria.getIdCategoria());
                            cargarLista();
                        })
                        .setNegativeButton("Cancelar", null)
                        .show();
            }
        }));
    }

    private void mostrarDialogoEditar(Categoria categoria) {
        ScrollView scroll = new ScrollView(this);
        LinearLayout contenedor = new LinearLayout(this);
        contenedor.setOrientation(LinearLayout.VERTICAL);
        contenedor.setPadding(50, 30, 50, 10);

        EditText campoNombre = new EditText(this);
        campoNombre.setText(categoria.getNombre());
        campoNombre.setHint("Nombre");
        contenedor.addView(campoNombre);

        EditText campoDescripcion = new EditText(this);
        campoDescripcion.setText(categoria.getDescripcion());
        campoDescripcion.setHint("Descripción");
        contenedor.addView(campoDescripcion);

        scroll.addView(contenedor);

        new AlertDialog.Builder(this)
                .setTitle("Modificar Categoría")
                .setView(scroll)
                .setPositiveButton("Guardar", (dialogo, boton) -> {
                    String nuevoNombre = campoNombre.getText().toString().trim();
                    String nuevaDescripcion = campoDescripcion.getText().toString().trim();
                    categoria.setNombre(nuevoNombre);
                    categoria.setDescripcion(nuevaDescripcion);
                    baseDatos.daoCategoria().actualizarCategoria(categoria.getIdCategoria(), nuevoNombre, nuevaDescripcion);
                    Toast.makeText(this, "Categoría actualizada", Toast.LENGTH_SHORT).show();
                    cargarLista();
                })
                .setNegativeButton("Cancelar", null)
                .show();
    }
}