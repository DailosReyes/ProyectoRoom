package com.example.proyectoroom.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Transaction;

import com.example.proyectoroom.entity.Categoria;
import com.example.proyectoroom.entity.CategoriaTarea;

import java.util.List;

@Dao
public interface DaoCategoria {

    @Query("SELECT * FROM categoria")
    List<Categoria> obtenerCategorias();

    @Query("SELECT * FROM categoria WHERE idCategoria = :idCategoria")
    Categoria obtenerCategoria(long idCategoria);

    @Insert
    void insertarCategoria(Categoria... categorias);

    @Query("UPDATE categoria SET nombre = :nombre, descripcion = :descripcion WHERE idCategoria = :idCategoria")
    void actualizarCategoria(long idCategoria, String nombre, String descripcion);

    @Query("DELETE FROM categoria WHERE idCategoria = :idCategoria")
    void eliminarCategoria(long idCategoria);

    @Transaction
    @Query("SELECT * FROM categoria")
    List<CategoriaTarea> getCategoriaTarea();
}
