package com.example.proyectoroom.activity;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.proyectoroom.R;
import com.example.proyectoroom.adapter.AdaptadorUsuario;
import com.example.proyectoroom.database.AppDatabase;
import com.example.proyectoroom.entity.Usuario;
import java.util.List;

public class ListaUsuariosActivity extends AppCompatActivity {
    private RecyclerView listaElementos;
    private AppDatabase baseDatos;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lista_general);

        baseDatos = AppDatabase.getInstance(this);
        Toolbar barra = findViewById(R.id.barraSuperior);
        barra.setTitle("Listado de Usuarios");
        setSupportActionBar(barra);
        if (getSupportActionBar() != null) getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        barra.setNavigationOnClickListener(v -> finish());

        listaElementos = findViewById(R.id.listaElementos);
        listaElementos.setLayoutManager(new LinearLayoutManager(this));

        findViewById(R.id.btnFlotanteAgregar).setOnClickListener(v ->
                startActivity(new Intent(this, UsuarioActivity.class)));
    }

    @Override
    protected void onResume() {
        super.onResume();
        cargarLista();
    }

    private void cargarLista() {
        List<Usuario> lista = baseDatos.daoUsuario().obtenerUsuarios();
        listaElementos.setAdapter(new AdaptadorUsuario(lista, new AdaptadorUsuario.AccionesUsuario() {
            @Override
            public void alEditar(Usuario usuario) {
                mostrarDialogoEditar(usuario);
            }

            @Override
            public void alEliminar(Usuario usuario) {
                new AlertDialog.Builder(ListaUsuariosActivity.this)
                        .setTitle("Eliminar Usuario")
                        .setMessage("¿Eliminar a " + usuario.getNombre() + "? Se borrarán sus tareas asociadas.")
                        .setPositiveButton("Eliminar", (dialogo, boton) -> {
                            baseDatos.daoUsuario().eliminarUsuario(usuario.getIdUsuario());
                            cargarLista();
                        })
                        .setNegativeButton("Cancelar", null)
                        .show();
            }
        }));
    }

    private void mostrarDialogoEditar(Usuario usuario) {
        LinearLayout contenedor = new LinearLayout(this);
        contenedor.setOrientation(LinearLayout.VERTICAL);
        contenedor.setPadding(50, 30, 50, 10);

        EditText campoNombre = new EditText(this);
        campoNombre.setText(usuario.getNombre());
        campoNombre.setHint("Nombre");
        contenedor.addView(campoNombre);

        EditText campoEmail = new EditText(this);
        campoEmail.setText(usuario.getEmail());
        campoEmail.setHint("Email");
        contenedor.addView(campoEmail);

        new AlertDialog.Builder(this)
                .setTitle("Modificar Usuario")
                .setView(contenedor)
                .setPositiveButton("Guardar", (dialogo, boton) -> {
                    String nuevoNombre = campoNombre.getText().toString().trim();
                    String nuevoEmail = campoEmail.getText().toString().trim();
                    usuario.setNombre(nuevoNombre);
                    usuario.setEmail(nuevoEmail);
                    baseDatos.daoUsuario().actualizarUsuario(usuario.getIdUsuario(), nuevoNombre, nuevoEmail);
                    Toast.makeText(this, "Usuario actualizado", Toast.LENGTH_SHORT).show();
                    cargarLista();
                })
                .setNegativeButton("Cancelar", null)
                .show();
    }
}