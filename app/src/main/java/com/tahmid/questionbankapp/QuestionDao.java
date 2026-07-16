package com.tahmid.questionbankapp;

import androidx.room.Dao;
import androidx.room.Query;
import java.util.List;

@Dao
public interface QuestionDao {
    @Query("SELECT * FROM bcs_questions WHERE field2 = :year")
    List<BcsQuestion> getQuestionsByYear(String year);
}