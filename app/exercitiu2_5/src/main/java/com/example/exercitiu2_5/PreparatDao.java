package com.example.exercitiu2_5;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface PreparatDao {
    @Insert
    void insert(Preparat p);

    @Query("SELECT * FROM preparate")
    List<Preparat> getAll();

    @Query("SELECT COUNT (*) FROM preparate")
    int getCount();

}
