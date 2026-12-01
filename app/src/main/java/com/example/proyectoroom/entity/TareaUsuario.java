package com.example.proyectoroom.entity;

import androidx.room.Embedded;
import androidx.room.Relation;

public class TareaUsuario {
    @Embedded
    private Usuario usuario;
    @Relation(
            parentColumn = "idUsuario",
            entityColumn = "idUsuario"
    )   
    private Tarea tarea;

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Tarea getTarea() {
        return tarea;
    }

    public void setTarea(Tarea tarea) {
        this.tarea = tarea;
    }

    @Override
    public String toString() {
        return "TareaUsuario{" +
                "usuario=" + usuario +
                ", tarea=" + tarea +
                '}';
    }
}
