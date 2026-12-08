package com.example.proyectoroom.activity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import com.example.proyectoroom.R;
import com.example.proyectoroom.database.AppDatabase;
import com.example.proyectoroom.entity.Usuario;

public class UsuarioActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_formulario_simple);

        View mainView = findViewById(R.id.main);
        if (mainView != null) {
            ViewCompat.setOnApplyWindowInsetsListener(mainView, (v, insets) -> {
                Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.ime());
                v.setPadding(bars.left, bars.top, bars.right, bars.bottom);
                return insets;
            });
        }

        Toolbar barra = findViewById(R.id.barraSuperior);
        barra.setTitle("Agregar Usuario");
        setSupportActionBar(barra);
        if (getSupportActionBar() != null) getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        barra.setNavigationOnClickListener(v -> finish());

        EditText campoNombre = findViewById(R.id.campoTexto1);
        EditText campoEmail = findViewById(R.id.campoTexto2);
        Button btnGuardar = findViewById(R.id.btnGuardar);

        campoNombre.setHint("Nombre");
        campoEmail.setHint("Email");
        btnGuardar.setText("Guardar Usuario");

        btnGuardar.setOnClickListener(v -> {
            String nombre = campoNombre.getText().toString().trim();
            String email = campoEmail.getText().toString().trim();
            if (nombre.isEmpty() || email.isEmpty()) {
                Toast.makeText(this, "Rellena todos los campos", Toast.LENGTH_SHORT).show();
                return;
            }
            Usuario usuario = new Usuario();
            usuario.setNombre(nombre);
            usuario.setEmail(email);
            AppDatabase.getInstance(this).daoUsuario().insertarUsuario(usuario);
            Toast.makeText(this, "Usuario guardado", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}