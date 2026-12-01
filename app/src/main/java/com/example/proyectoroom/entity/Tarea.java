package com.example.proyectoroom.entity;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "tarea")
public class Tarea {

    @PrimaryKey(autoGenerate = true)
    @NonNull
    public long idTarea;
    public String titulo;
    public String descripcion;
    public String fecha;
    public boolean completada;
    @NonNull
    public long idCategoria;
    @NonNull
    public long idUsuario;

    public Tarea(String titulo, String descripcion, String fecha, boolean completada, long idCategoria, long idUsuario) {
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.fecha = fecha;
        this.completada = completada;
        this.idCategoria = idCategoria;
        this.idUsuario = idUsuario;
    }

    public Tarea() {
    }

    @NonNull
    public long getIdTarea() { return idTarea; }
    public void setIdTarea(@NonNull long idTarea) { this.idTarea = idTarea; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public String getFecha() { return fecha; }
    public void setFecha(String fecha) { this.fecha = fecha; }

    public boolean isCompletada() { return completada; }
    public void setCompletada(boolean completada) { this.completada = completada; }

    public long getIdCategoria() { return idCategoria; }
    public void setIdCategoria(long idCategoria) { this.idCategoria = idCategoria; }

    public long getIdUsuario() { return idUsuario; }
    public void setIdUsuario(long idUsuario) { this.idUsuario = idUsuario; }
}