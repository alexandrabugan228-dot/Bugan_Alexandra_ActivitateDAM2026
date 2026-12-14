package com.example.exercitiu2_4;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface FilmDAO {

    @Insert
    void insert(Film f);

    @Query("SELECT * FROM filme")
    List<Film> getAll();

    @Query("SELECT *  FROM filme WHERE vazut=:vazut")
    List<Film> getByVazut(boolean vazut);

    @Query("SELECT COUNT (*) FROM filme")
    int getCount();

    @Query("DELETE FROM filme")
    int deleteAll();

    @Update
    int update(Film f);

    @Delete
    int delete(Film f);


}
