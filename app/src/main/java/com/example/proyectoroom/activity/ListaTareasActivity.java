package com.example.proyectoroom.activity;

import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Spinner;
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
import com.example.proyectoroom.adapter.AdaptadorTarea;
import com.example.proyectoroom.database.AppDatabase;
import com.example.proyectoroom.entity.Categoria;
import com.example.proyectoroom.entity.Tarea;
import com.example.proyectoroom.entity.Usuario;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

public class ListaTareasActivity extends AppCompatActivity {

    private AppDatabase baseDatos;
    private RecyclerView listaTareas;
    private Spinner desplegableFiltroUsuario, desplegableFiltroCategoria;

    private List<Usuario> todosLosUsuarios = new ArrayList<>();
    private List<Categoria> todasLasCategorias = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_lista_tareas);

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
        barra.setTitle("Listado de Tareas");
        setSupportActionBar(barra);
        if (getSupportActionBar() != null) getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        barra.setNavigationOnClickListener(v -> finish());

        desplegableFiltroUsuario = findViewById(R.id.desplegableFiltroUsuario);
        desplegableFiltroCategoria = findViewById(R.id.desplegableFiltroCategoria);
        listaTareas = findViewById(R.id.listaTareas);
        listaTareas.setLayoutManager(new LinearLayoutManager(this));

        findViewById(R.id.btnFlotanteAgregarTarea).setOnClickListener(v ->
                startActivity(new Intent(this, NuevaTareaActivity.class)));
    }

    @Override
    protected void onResume() {
        super.onResume();
        cargarDesplegablesFiltro();
        aplicarFiltros();
    }

    private void cargarDesplegablesFiltro() {
        todosLosUsuarios = baseDatos.daoUsuario().obtenerUsuarios();
        todasLasCategorias = baseDatos.daoCategoria().obtenerCategorias();

        List<Usuario> opcionesUsuario = new ArrayList<>();
        Usuario opcionTodosU = new Usuario();
        opcionTodosU.setIdUsuario(-1);
        opcionTodosU.setNombre("Todos los usuarios");
        opcionesUsuario.add(opcionTodosU);
        opcionesUsuario.addAll(todosLosUsuarios);

        ArrayAdapter<Usuario> adaptadorUsuario = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_item, opcionesUsuario);
        adaptadorUsuario.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        desplegableFiltroUsuario.setAdapter(adaptadorUsuario);

        List<Categoria> opcionesCategoria = new ArrayList<>();
        Categoria opcionTodasC = new Categoria();
        opcionTodasC.setIdCategoria(-1);
        opcionTodasC.setNombre("Todas las categorías");
        opcionesCategoria.add(opcionTodasC);
        opcionesCategoria.addAll(todasLasCategorias);

        ArrayAdapter<Categoria> adaptadorCategoria = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_item, opcionesCategoria);
        adaptadorCategoria.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        desplegableFiltroCategoria.setAdapter(adaptadorCategoria);

        AdapterView.OnItemSelectedListener escuchadorFiltro = new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                aplicarFiltros();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        };

        desplegableFiltroUsuario.setOnItemSelectedListener(escuchadorFiltro);
        desplegableFiltroCategoria.setOnItemSelectedListener(escuchadorFiltro);
    }

    private void aplicarFiltros() {
        Usuario usuarioFiltro = (Usuario) desplegableFiltroUsuario.getSelectedItem();
        Categoria categoriaFiltro = (Categoria) desplegableFiltroCategoria.getSelectedItem();

        List<Tarea> todasLasTareas = baseDatos.daoTarea().obtenerTareas();
        List<Tarea> tareasFiltradas = new ArrayList<>();

        for (Tarea t : todasLasTareas) {
            boolean coincideUsuario = (usuarioFiltro == null || usuarioFiltro.getIdUsuario() == -1
                    || t.getIdUsuario() == usuarioFiltro.getIdUsuario());
            boolean coincideCategoria = (categoriaFiltro == null || categoriaFiltro.getIdCategoria() == -1
                    || t.getIdCategoria() == categoriaFiltro.getIdCategoria());

            if (coincideUsuario && coincideCategoria) {
                tareasFiltradas.add(t);
            }
        }

        listaTareas.setAdapter(new AdaptadorTarea(tareasFiltradas, todosLosUsuarios, todasLasCategorias, new AdaptadorTarea.AccionesTarea() {
            @Override
            public void alEditar(Tarea tarea) {
                mostrarDialogoEditar(tarea);
            }

            @Override
            public void alEliminar(Tarea tarea) {
                new AlertDialog.Builder(ListaTareasActivity.this)
                        .setTitle("Eliminar Tarea")
                        .setMessage("¿Seguro que quieres borrar '" + tarea.getTitulo() + "'?")
                        .setPositiveButton("Eliminar", (dialogo, boton) -> {
                            baseDatos.daoTarea().eliminarTarea(tarea.getIdTarea());
                            aplicarFiltros();
                        })
                        .setNegativeButton("Cancelar", null)
                        .show();
            }
        }));
    }

    private void mostrarDialogoEditar(Tarea tarea) {
        ScrollView scroll = new ScrollView(this);
        LinearLayout contenedor = new LinearLayout(this);
        contenedor.setOrientation(LinearLayout.VERTICAL);
        contenedor.setPadding(50, 30, 50, 10);

        EditText campoTitulo = new EditText(this);
        campoTitulo.setText(tarea.getTitulo());
        campoTitulo.setHint("Título");
        contenedor.addView(campoTitulo);

        EditText campoDescripcion = new EditText(this);
        campoDescripcion.setText(tarea.getDescripcion());
        campoDescripcion.setHint("Descripción");
        contenedor.addView(campoDescripcion);

        EditText campoFecha = new EditText(this);
        campoFecha.setText(tarea.getFecha());
        campoFecha.setHint("Fecha");
        campoFecha.setFocusable(false);
        campoFecha.setOnClickListener(v -> {
            Calendar cal = Calendar.getInstance();
            new DatePickerDialog(this, (vista, anio, mes, dia) -> {
                campoFecha.setText(String.format(Locale.getDefault(), "%02d/%02d/%04d", dia, mes + 1, anio));
            }, cal.get(Calendar.YEAR), cal.get(Calendar.MONTH), cal.get(Calendar.DAY_OF_MONTH)).show();
        });
        contenedor.addView(campoFecha);

        CheckBox casillaCompletada = new CheckBox(this);
        casillaCompletada.setText("Completada");
        casillaCompletada.setChecked(tarea.isCompletada());
        contenedor.addView(casillaCompletada);

        Spinner desplegableUsuario = new Spinner(this);
        desplegableUsuario.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, todosLosUsuarios));
        for (int i = 0; i < todosLosUsuarios.size(); i++) {
            if (todosLosUsuarios.get(i).getIdUsuario() == tarea.getIdUsuario()) {
                desplegableUsuario.setSelection(i);
                break;
            }
        }
        contenedor.addView(desplegableUsuario);

        Spinner desplegableCategoria = new Spinner(this);
        desplegableCategoria.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, todasLasCategorias));
        for (int i = 0; i < todasLasCategorias.size(); i++) {
            if (todasLasCategorias.get(i).getIdCategoria() == tarea.getIdCategoria()) {
                desplegableCategoria.setSelection(i);
                break;
            }
        }
        contenedor.addView(desplegableCategoria);

        scroll.addView(contenedor);

        new AlertDialog.Builder(this)
                .setTitle("Modificar Tarea")
                .setView(scroll)
                .setPositiveButton("Guardar", (dialogo, boton) -> {
                    String nuevoTitulo = campoTitulo.getText().toString().trim();
                    if (nuevoTitulo.isEmpty()) {
                        Toast.makeText(this, "El título no puede estar vacío", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    String nuevaDescripcion = campoDescripcion.getText().toString().trim();
                    String nuevaFecha = campoFecha.getText().toString().trim();
                    boolean completada = casillaCompletada.isChecked();
                    long idUsuario = tarea.getIdUsuario();
                    long idCategoria = tarea.getIdCategoria();
                    if (desplegableUsuario.getSelectedItem() != null) {
                        idUsuario = ((Usuario) desplegableUsuario.getSelectedItem()).getIdUsuario();
                    }
                    if (desplegableCategoria.getSelectedItem() != null) {
                        idCategoria = ((Categoria) desplegableCategoria.getSelectedItem()).getIdCategoria();
                    }

                    tarea.setTitulo(nuevoTitulo);
                    tarea.setDescripcion(nuevaDescripcion);
                    tarea.setFecha(nuevaFecha);
                    tarea.setCompletada(completada);
                    tarea.setIdUsuario(idUsuario);
                    tarea.setIdCategoria(idCategoria);

                    baseDatos.daoTarea().actualizarTarea(
                            tarea.getIdTarea(),
                            nuevoTitulo,
                            nuevaDescripcion,
                            nuevaFecha,
                            completada,
                            idCategoria,
                            idUsuario
                    );
                    Toast.makeText(this, "Tarea actualizada", Toast.LENGTH_SHORT).show();
                    aplicarFiltros();
                })
                .setNegativeButton("Cancelar", null)
                .show();
    }
}
