package com.example.proyectoroom.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import com.example.proyectoroom.entity.Tarea;

import java.util.List;

@Dao
public interface DaoTarea {
    @Query("SELECT * FROM tarea")
    List<Tarea> getAll();

    @Query("SELECT * FROM tarea")
    List<Tarea> obtenerTareas();

    @Query("SELECT * FROM tarea WHERE idTarea = :idTarea")
    Tarea obtenerTarea(int idTarea);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(Tarea tarea);

    @Insert
    void insertarTarea(Tarea...usuarios);

    @Update
    void update(Tarea tarea);

    @Query("Update tarea SET titulo = :titulo, descripcion = :descripcion WHERE idTarea = :idTarea")
    void actualizarTarea(int idTarea, String titulo, String descripcion);

    @Delete
    void delete(Tarea tarea);

    @Query("Delete FROM tarea WHERE idTarea = :idTarea")
    void eliminarTarea(int idTarea);

}