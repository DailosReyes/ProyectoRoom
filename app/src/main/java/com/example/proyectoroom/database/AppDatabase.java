package com.example.proyectoroom.database;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.example.proyectoroom.dao.DaoCategoria;
import com.example.proyectoroom.dao.DaoTarea;
import com.example.proyectoroom.dao.DaoUsuario;
import com.example.proyectoroom.entity.Categoria;
import com.example.proyectoroom.entity.Tarea;
import com.example.proyectoroom.entity.Usuario;

@Database(
        entities = {Usuario.class, Categoria.class, Tarea.class},
        version = 1,
        exportSchema = false
)
public abstract class AppDatabase extends RoomDatabase {

    private static volatile AppDatabase INSTANCE;

    public abstract DaoUsuario daoUsuario();
    public abstract DaoCategoria daoCategoria();
    public abstract DaoTarea daoTarea();

    public static AppDatabase getInstance(Context context) {
        if (INSTANCE == null) {
            synchronized (AppDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(
                            context.getApplicationContext(),
                            AppDatabase.class,
                            "proyectoroom_db"
                    )
                    .allowMainThreadQueries()
                    .fallbackToDestructiveMigration()
                    .build();
                }
            }
        }
        return INSTANCE;
    }
}