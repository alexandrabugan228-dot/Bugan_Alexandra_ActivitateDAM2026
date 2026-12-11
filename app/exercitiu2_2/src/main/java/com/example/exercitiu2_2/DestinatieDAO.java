package com.example.exercitiu2_2;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface DestinatieDAO {
    @Insert
    long insert(Destinatie d);

    @Query("SELECT * FROM destinatii")
    List<Destinatie> getAll();

    @Query("SELECT * FROM destinatii WHERE esteDeparte = :departe")
    List<Destinatie> getByDeparte(boolean departe);

    @Update
    int update(Destinatie d);

    @Delete
    int delete(Destinatie d);

    @Query("DELETE FROM destinatii") int deleteAll();
    @Query("SELECT COUNT(*) FROM destinatii") int count();

}
