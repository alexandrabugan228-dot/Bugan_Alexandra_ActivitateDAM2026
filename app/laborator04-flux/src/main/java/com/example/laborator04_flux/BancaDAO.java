package com.example.laborator04_flux;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface BancaDAO {

    @Insert
    long insert(Banca banca);

    @Query("SELECT * FROM banci")
    List<Banca> getAll();

    @Query("SELECT * FROM banci WHERE culoare = :culoare")
    List<Banca> getByCuloare(String culoare);

    @Update
    int update(Banca banca);

    @Delete
    void delete(Banca banca);

    @Query("DELETE FROM banci")
    void deleteAll();

    @Query("SELECT COUNT(*) FROM banci")
    int count();
}