package com.example.proyectoroom.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import com.example.proyectoroom.entity.Tarea;

import java.util.List;

@Dao
public interface DaoTarea {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    Long insert(Tarea tarea);

    @Query("SELECT * FROM tarea")
    List<Tarea> getAll();

    @Update
    void update(Tarea tarea);
}