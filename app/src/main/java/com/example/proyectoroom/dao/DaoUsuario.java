package com.example.proyectoroom.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Transaction;

import com.example.proyectoroom.entity.TareaUsuario;
import com.example.proyectoroom.entity.Usuario;

import java.util.List;

@Dao
public interface DaoUsuario {

    @Query("SELECT * FROM usuario")
    List<Usuario> obtenerUsuarios();

    @Query("SELECT * FROM usuario WHERE idUsuario = :idusuario")
    Usuario obtenerUsuario(long idusuario);

    @Insert
    void insertarUsuario(Usuario... usuarios);

    @Query("UPDATE usuario SET nombre = :nombre, email = :email WHERE idUsuario = :idusuario")
    void actualizarUsuario(long idusuario, String nombre, String email);

    @Query("DELETE FROM usuario WHERE idUsuario = :idusuario")
    void eliminarUsuario(long idusuario);

    @Transaction
    @Query("SELECT * FROM usuario")
    List<TareaUsuario> getTareaUsuario();
}
