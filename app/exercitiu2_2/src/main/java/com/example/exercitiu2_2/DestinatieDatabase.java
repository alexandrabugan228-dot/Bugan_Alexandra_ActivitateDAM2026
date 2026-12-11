package com.example.exercitiu2_2;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

@Database(entities = {Destinatie.class}, version =1, exportSchema = false)
public abstract class DestinatieDatabase  extends RoomDatabase {
    public abstract DestinatieDAO destinatieDAO();
    private static DestinatieDatabase instance;
    public static DestinatieDatabase getInstance(Context context){
        if(instance==null){
            instance= Room.databaseBuilder(context.getApplicationContext(),
                    DestinatieDatabase.class, "destinatii.db")
                    .allowMainThreadQueries().build();
        }

        return instance;
    }

}
