package com.example.proyectoroom.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.example.proyectoroom.entity.Tarea;

import java.util.List;

@Dao
public interface DaoTarea {

    @Query("SELECT * FROM tarea")
    List<Tarea> obtenerTareas();

    @Query("SELECT * FROM tarea WHERE idTarea = :idTarea")
    Tarea obtenerTarea(long idTarea);

    @Insert
    void insertarTarea(Tarea... tareas);

    @Query("UPDATE tarea SET titulo = :titulo, descripcion = :descripcion, fecha = :fecha, completada = :completada, idCategoria = :idCategoria, idUsuario = :idUsuario WHERE idTarea = :idTarea")
    void actualizarTarea(long idTarea, String titulo, String descripcion, String fecha, boolean completada, long idCategoria, long idUsuario);

    @Query("DELETE FROM tarea WHERE idTarea = :idTarea")
    void eliminarTarea(long idTarea);

    @Query("DELETE FROM tarea WHERE idUsuario = :idUsuario")
    void eliminarTareasPorUsuario(long idUsuario);
}
