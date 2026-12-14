package com.example.exercitiu2_5;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

@Database(entities = {Preparat.class}, version = 1, exportSchema = false)
public abstract class PreparatDatabase extends RoomDatabase {
    public abstract PreparatDao preparatDao();
    public static PreparatDatabase instance;

    public static PreparatDatabase getInstance(Context ctx){
        if(instance==null){
            instance = Room.databaseBuilder(ctx.getApplicationContext(),
                    PreparatDatabase.class, "preparate.db")
                    .allowMainThreadQueries().build();
        }
        return instance;
    }
}
