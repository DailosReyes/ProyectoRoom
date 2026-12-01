package com.example.proyectoroom.entity;

import androidx.room.Embedded;
import androidx.room.Relation;

import java.util.List;

public class CategoriaTarea {
    @Embedded
    private Categoria categoria;
    @Relation(
            parentColumn = "idCategoria",
            entityColumn = "idCategoria"
    )
    private List<Tarea> tareas;

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public List<Tarea> getTareas() {
        return tareas;
    }

    public void setTareas(List<Tarea> tareas) {
        this.tareas = tareas;
    }
}
