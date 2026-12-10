package com.example.exercitiupttest2_1;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface AnimalDao {
    @Insert
    long insert(AnimalDB animalDB);

    @Query("SELECT * FROM animale")
    List<AnimalDB> getAll();

    @Query("SELECT * FROM animale WHERE specie=:specie")
    List<AnimalDB> getBySpecie(String specie);

    @Update
    int update(AnimalDB a);

    @Delete
    int delete(AnimalDB animalDB);

    @Query("DELETE FROM animale")
    int deleteAll();

    @Query("SELECT COUNT(*) FROM animale")
    int count();


}
