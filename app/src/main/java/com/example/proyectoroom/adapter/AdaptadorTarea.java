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
import com.example.proyectoroom.entity.Tarea;
import com.example.proyectoroom.entity.Usuario;
import java.util.List;

public class AdaptadorTarea extends RecyclerView.Adapter<AdaptadorTarea.ContenedorVista> {

    public interface AccionesTarea {
        void alEditar(Tarea tarea);
        void alEliminar(Tarea tarea);
    }

    private final List<Tarea> listaTareas;
    private final List<Usuario> listaUsuarios;
    private final List<Categoria> listaCategorias;
    private final AccionesTarea acciones;

    public AdaptadorTarea(List<Tarea> listaTareas, List<Usuario> listaUsuarios, List<Categoria> listaCategorias, AccionesTarea acciones) {
        this.listaTareas = listaTareas;
        this.listaUsuarios = listaUsuarios;
        this.listaCategorias = listaCategorias;
        this.acciones = acciones;
    }

    @NonNull
    @Override
    public ContenedorVista onCreateViewHolder(@NonNull ViewGroup padre, int tipoVista) {
        View vista = LayoutInflater.from(padre.getContext()).inflate(R.layout.item_tarjeta, padre, false);
        return new ContenedorVista(vista);
    }

    @Override
    public void onBindViewHolder(@NonNull ContenedorVista vista, int posicion) {
        Tarea tarea = listaTareas.get(posicion);

        vista.icono.setImageResource(android.R.drawable.ic_menu_edit);
        vista.textoId.setText("ID: " + tarea.getIdTarea());
        vista.textoTitulo.setText(tarea.getTitulo());

        String estado = tarea.isCompletada() ? "Completada: Sí" : "Completada: No";
        vista.textoSubtitulo.setText(tarea.getDescripcion() + "\nFecha: " + tarea.getFecha() + " | " + estado);

        String nombreUsuario = buscarNombreUsuario(tarea.getIdUsuario());
        String nombreCategoria = buscarNombreCategoria(tarea.getIdCategoria());

        vista.textoExtra.setVisibility(View.VISIBLE);
        vista.textoExtra.setText("Usuario: " + nombreUsuario + "  •  Categoría: " + nombreCategoria);

        vista.btnEditar.setOnClickListener(v -> acciones.alEditar(tarea));
        vista.btnEliminar.setOnClickListener(v -> acciones.alEliminar(tarea));
    }

    private String buscarNombreUsuario(long idUsuario) {
        for (Usuario usuario : listaUsuarios) {
            if (usuario.getIdUsuario() == idUsuario) {
                return usuario.getNombre();
            }
        }
        return "Desconocido";
    }

    private String buscarNombreCategoria(long idCategoria) {
        for (Categoria categoria : listaCategorias) {
            if (categoria.getIdCategoria() == idCategoria) {
                return categoria.getNombre();
            }
        }
        return "Sin categoría";
    }

    @Override
    public int getItemCount() {
        return listaTareas.size();
    }

    static class ContenedorVista extends RecyclerView.ViewHolder {
        ImageView icono;
        TextView textoId, textoTitulo, textoSubtitulo, textoExtra;
        ImageButton btnEditar, btnEliminar;

        ContenedorVista(@NonNull View vista) {
            super(vista);
            icono = vista.findViewById(R.id.iconoElemento);
            textoId = vista.findViewById(R.id.textoIdElemento);
            textoTitulo = vista.findViewById(R.id.textoTituloElemento);
            textoSubtitulo = vista.findViewById(R.id.textoSubtituloElemento);
            textoExtra = vista.findViewById(R.id.textoExtraElemento);
            btnEditar = vista.findViewById(R.id.btnEditarElemento);
            btnEliminar = vista.findViewById(R.id.btnEliminarElemento);
        }
    }
}
