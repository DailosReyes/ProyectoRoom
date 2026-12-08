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
import com.example.proyectoroom.entity.Categoria;
import java.util.List;

public class AdaptadorCategoria extends RecyclerView.Adapter<AdaptadorCategoria.ContenedorVista> {
    public interface AccionesCategoria {
        void alEditar(Categoria categoria);
        void alEliminar(Categoria categoria);
    }

    private final List<Categoria> lista;
    private final AccionesCategoria acciones;

    public AdaptadorCategoria(List<Categoria> lista, AccionesCategoria acciones) {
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
        Categoria categoria = lista.get(posicion);
        vista.icono.setImageResource(android.R.drawable.ic_menu_agenda);
        vista.textoId.setText("ID: " + categoria.getIdCategoria());
        vista.textoTitulo.setText(categoria.getNombre());
        vista.textoSubtitulo.setText(categoria.getDescripcion());
        vista.btnEditar.setOnClickListener(v -> acciones.alEditar(categoria));
        vista.btnEliminar.setOnClickListener(v -> acciones.alEliminar(categoria));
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