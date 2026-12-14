package com.example.exercitiu2_4;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

@Database(entities = {Film.class}, version = 1, exportSchema = false)
public abstract  class FilmDatabase extends RoomDatabase {
    public abstract FilmDAO filmDao();
    public static  FilmDatabase instance;

    public static FilmDatabase getInstance(Context ctx){
        if(instance==null){
            instance= Room.databaseBuilder(ctx.getApplicationContext(),
                    FilmDatabase.class, "filme.db").allowMainThreadQueries()
                    .build();
        }
        return instance;
    }
}
