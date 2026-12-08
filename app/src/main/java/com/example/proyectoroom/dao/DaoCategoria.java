package com.example.proyectoroom.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Transaction;
import androidx.room.Update;

import com.example.proyectoroom.entity.Categoria;
import com.example.proyectoroom.entity.CategoriaTarea;

import java.util.List;

@Dao
public interface DaoCategoria {
    @Query("SELECT * FROM categoria")
    List<Categoria> getAll();

    @Query("SELECT * FROM categoria")
    List<Categoria> obtenerCategorias();

    @Query("SELECT * FROM categoria WHERE idCategoria = :idCategoria")
    Categoria obtenerCategoria(int idCategoria);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(Categoria categoria);

    @Insert
    void insertarCategoria(Categoria...categorias);

    @Update
    void update(Categoria categoria);

    @Query("Update categoria SET nombre = :nombre, descripcion = :descripcion WHERE idCategoria = :idCategoria")
    void actualizarCategoria(int idCategoria, String nombre, String descripcion);

    @Delete
    void delete(Categoria categoria);

    @Query("Delete FROM categoria WHERE idCategoria = :idCategoria")
    void eliminarCategoria(int idCategoria);

    @Transaction
    @Query("Select * from categoria")
    List<CategoriaTarea> getCategoriaTarea();
}
