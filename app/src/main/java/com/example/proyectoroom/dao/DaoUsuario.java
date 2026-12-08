package com.example.proyectoroom.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Transaction;
import androidx.room.Update;

import com.example.proyectoroom.entity.TareaUsuario;
import com.example.proyectoroom.entity.Usuario;

import java.util.List;

@Dao
public interface DaoUsuario {
    @Query("SELECT * FROM usuario")
    List<Usuario> getAll();

    @Query("SELECT * FROM usuario")
    List<Usuario> obtenerUsuarios();

    @Query("SELECT * FROM usuario WHERE idUsuario = :idusuario")
    Usuario obtenerUsuario(int idusuario);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(Usuario usuario);

    @Insert
    void insertarUsuario(Usuario...usuarios);

    @Update
    void update(Usuario usuario);

    @Query("Update usuario SET nombre = :nombre, email = :email WHERE idUsuario = :idusuario")
    void actualizarUsuario(int idusuario, String nombre, String email);

    @Delete
    void delete(Usuario usuario);

    @Query("Delete FROM usuario WHERE idUsuario = :idusuario")
    void eliminarUsuario(int idusuario);

    @Transaction
    @Query("Select * from usuario")
    List<TareaUsuario> getTareaUsuario();

}
