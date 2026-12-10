package com.example.exercitiupttest2_1;

import android.content.Context;
import android.view.View;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

@Database(entities={AnimalDB.class}, version =1, exportSchema = false)
public abstract class AnimalDatabase extends RoomDatabase {

    public abstract AnimalDao animalDao();

    private static AnimalDatabase instance;

    public static AnimalDatabase getInstance(Context context) {
        if (instance == null) {
            instance = Room.databaseBuilder(
                            context.getApplicationContext(),
                            AnimalDatabase.class,
                            "animale.db")
                    .allowMainThreadQueries().build();
        }
        return instance;
    }
}



