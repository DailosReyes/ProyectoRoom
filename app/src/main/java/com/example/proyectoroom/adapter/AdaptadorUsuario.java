package com.example.proyectoroom.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.proyectoroom.R;
import com.example.proyectoroom.entity.Usuario;
import java.util.List;

public class AdaptadorUsuario extends RecyclerView.Adapter<AdaptadorUsuario.ContenedorVista> {
    public interface AccionesUsuario {
        void alEditar(Usuario usuario);
        void alEliminar(Usuario usuario);
    }

    private final List<Usuario> lista;
    private final AccionesUsuario acciones;

    public AdaptadorUsuario(List<Usuario> lista, AccionesUsuario acciones) {
        this.lista = lista;
        this.acciones = acciones;
    }

    @NonNull
    @Override
    public ContenedorVista onCreateViewHolder(@NonNull ViewGroup padre, int tipoVista) {
        return new ContenedorVista(LayoutInflater.from(padre.getContext()).inflate(R.layout.item_tarjeta, padre, false));
    }

    @Override
    public void onBindViewHolder(@NonNull ContenedorVista vista, int posicion) {
        Usuario usuario = lista.get(posicion);
        vista.icono.setImageResource(android.R.drawable.ic_menu_myplaces);
        vista.textoId.setText("ID: " + usuario.getIdUsuario());
        vista.textoTitulo.setText(usuario.getNombre());
        vista.textoSubtitulo.setText(usuario.getEmail());
        vista.btnEditar.setOnClickListener(v -> acciones.alEditar(usuario));
        vista.btnEliminar.setOnClickListener(v -> acciones.alEliminar(usuario));
    }

    @Override
    public int getItemCount() { return lista.size(); }

    static class ContenedorVista extends RecyclerView.ViewHolder {
        ImageView icono;
        TextView textoId, textoTitulo, textoSubtitulo;
        ImageButton btnEditar, btnEliminar;

        ContenedorVista(@NonNull View vista) {
            super(vista);
            icono = vista.findViewById(R.id.iconoElemento);
            textoId = vista.findViewById(R.id.textoIdElemento);
            textoTitulo = vista.findViewById(R.id.textoTituloElemento);
            textoSubtitulo = vista.findViewById(R.id.textoSubtituloElemento);
            btnEditar = vista.findViewById(R.id.btnEditarElemento);
            btnEliminar = vista.findViewById(R.id.btnEliminarElemento);
        }
    }
}