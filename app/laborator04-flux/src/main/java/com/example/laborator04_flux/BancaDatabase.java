package com.example.laborator04_flux;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

@Database(entities = {Banca.class}, version = 1, exportSchema = false)
public abstract class BancaDatabase extends RoomDatabase {

    public abstract BancaDAO bancaDao();

    private static BancaDatabase instanta = null;

    public static synchronized BancaDatabase getInstance(Context context) {
        if (instanta == null) {
            instanta = Room.databaseBuilder(
                            context.getApplicationContext(),
                            BancaDatabase.class,
                            "banci.db")
                    .allowMainThreadQueries()
                    .build();
        }
        return instanta;
    }
}