package com.example.proyectoroom.entity;

import androidx.room.Embedded;
import androidx.room.Relation;

import java.util.List;

public class TareaUsuario {
    @Embedded
    private Usuario usuario;
    @Relation(
            parentColumn = "idUsuario",
            entityColumn = "idUsuario"
    )   
    private List<Tarea> tareas;

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public List<Tarea> getTarea() {
        return tareas;
    }

    public void setTarea(List<Tarea> tareas) {
        this.tareas = tareas;
    }

    public List<Tarea> getTareas() {
        return tareas;
    }

    public void setTareas(List<Tarea> tareas) {
        this.tareas = tareas;
    }

    @Override
    public String toString() {
        return "TareaUsuario{" +
                "usuario=" + usuario +
                ", tarea=" + tareas +
                '}';
    }
}
