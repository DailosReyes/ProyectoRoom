package com.example.proyectoroom.activity;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import com.example.proyectoroom.R;
import com.example.proyectoroom.database.AppDatabase;
import com.example.proyectoroom.entity.Categoria;
import com.example.proyectoroom.entity.Tarea;
import com.example.proyectoroom.entity.Usuario;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

public class NuevaTareaActivity extends AppCompatActivity {

    private EditText campoTitulo, campoDescripcion, campoFecha;
    private CheckBox casillaCompletada;
    private Spinner desplegableUsuario, desplegableCategoria;
    private AppDatabase baseDatos;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_nueva_tarea);

        View mainView = findViewById(R.id.main);
        if (mainView != null) {
            ViewCompat.setOnApplyWindowInsetsListener(mainView, (v, insets) -> {
                Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.ime());
                v.setPadding(bars.left, bars.top, bars.right, bars.bottom);
                return insets;
            });
        }

        baseDatos = AppDatabase.getInstance(this);

        Toolbar barra = findViewById(R.id.barraSuperior);
        barra.setTitle("Agregar Tarea");
        setSupportActionBar(barra);
        if (getSupportActionBar() != null) getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        barra.setNavigationOnClickListener(v -> finish());

        campoTitulo = findViewById(R.id.campoTituloTarea);
        campoDescripcion = findViewById(R.id.campoDescripcionTarea);
        campoFecha = findViewById(R.id.campoFechaTarea);
        casillaCompletada = findViewById(R.id.casillaCompletada);
        desplegableUsuario = findViewById(R.id.desplegableUsuarioTarea);
        desplegableCategoria = findViewById(R.id.desplegableCategoriaTarea);
        Button btnGuardar = findViewById(R.id.btnGuardarTarea);

        cargarDesplegables();

        campoFecha.setOnClickListener(v -> mostrarSelectorFecha());
        btnGuardar.setOnClickListener(v -> guardarTarea());
    }

    private void cargarDesplegables() {
        List<Usuario> listaUsuarios = baseDatos.daoUsuario().obtenerUsuarios();
        List<Categoria> listaCategorias = baseDatos.daoCategoria().obtenerCategorias();

        if (listaUsuarios.isEmpty() || listaCategorias.isEmpty()) {
            Toast.makeText(this, "Debes crear al menos un usuario y una categoría antes", Toast.LENGTH_LONG).show();
            finish();
            return;
        }

        ArrayAdapter<Usuario> adaptadorUsuarios = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_item, listaUsuarios);
        adaptadorUsuarios.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        desplegableUsuario.setAdapter(adaptadorUsuarios);

        ArrayAdapter<Categoria> adaptadorCategorias = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_item, listaCategorias);
        adaptadorCategorias.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        desplegableCategoria.setAdapter(adaptadorCategorias);
    }

    private void mostrarSelectorFecha() {
        Calendar calendario = Calendar.getInstance();
        new DatePickerDialog(this, (vista, anio, mes, dia) -> {
            String fechaFormateada = String.format(Locale.getDefault(), "%02d/%02d/%04d", dia, mes + 1, anio);
            campoFecha.setText(fechaFormateada);
        }, calendario.get(Calendar.YEAR), calendario.get(Calendar.MONTH), calendario.get(Calendar.DAY_OF_MONTH)).show();
    }

    private void guardarTarea() {
        String titulo = campoTitulo.getText().toString().trim();
        String descripcion = campoDescripcion.getText().toString().trim();
        String fecha = campoFecha.getText().toString().trim();

        if (titulo.isEmpty() || fecha.isEmpty()) {
            Toast.makeText(this, "El título y la fecha son obligatorios", Toast.LENGTH_SHORT).show();
            return;
        }

        Usuario usuarioSeleccionado = (Usuario) desplegableUsuario.getSelectedItem();
        Categoria categoriaSeleccionada = (Categoria) desplegableCategoria.getSelectedItem();

        Tarea nuevaTarea = new Tarea();
        nuevaTarea.setTitulo(titulo);
        nuevaTarea.setDescripcion(descripcion);
        nuevaTarea.setFecha(fecha);
        nuevaTarea.setCompletada(casillaCompletada.isChecked());
        nuevaTarea.setIdUsuario(usuarioSeleccionado.getIdUsuario());
        nuevaTarea.setIdCategoria(categoriaSeleccionada.getIdCategoria());

        baseDatos.daoTarea().insertarTarea(nuevaTarea);
        Toast.makeText(this, "Tarea guardada correctamente", Toast.LENGTH_SHORT).show();
        finish();
    }
}
