package com.example.proyectoroom.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Transaction;

import com.example.proyectoroom.entity.Categoria;
import com.example.proyectoroom.entity.CategoriaTarea;
import com.example.proyectoroom.entity.TareaUsuario;
import com.example.proyectoroom.entity.Usuario;

import java.util.List;

@Dao
public interface DaoCategoria {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    Long insert(Categoria usuario);

    @Query("Select * from categoria")
    List<Categoria> getAll();

    @Transaction
    @Query("Select * from categoria")
    List<CategoriaTarea> getCategoriaTarea();
}
