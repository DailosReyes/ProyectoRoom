package com.example.proyectoroom.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Transaction;

import com.example.proyectoroom.entity.TareaUsuario;
import com.example.proyectoroom.entity.Usuario;

import java.util.List;

@Dao
public interface DaoUsuario {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    Long insert(Usuario usuario);

    @Query("Select * from usuario")
    List<Usuario> getAll();

    @Transaction
    @Query("Select * from usuario")
    List<TareaUsuario> getTareaUsuario();

}
