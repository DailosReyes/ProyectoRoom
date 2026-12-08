package com.example.proyectoroom.entity;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "categoria")
public class Categoria {

    @PrimaryKey(autoGenerate = true)
    @NonNull
    public long idCategoria;
    public String nombre;
    public String descripcion;

    public Categoria(String nombre, String descripcion) {
        this.nombre = nombre;
        this.descripcion = descripcion;
    }

    public Categoria() {
    }

    @NonNull
    public long getIdCategoria() { return idCategoria; }
    public void setIdCategoria(@NonNull long idCategoria) { this.idCategoria = idCategoria; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    @NonNull
    @Override
    public String toString() {
        return nombre != null ? nombre : "";
    }
}