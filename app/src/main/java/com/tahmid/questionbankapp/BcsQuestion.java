package com.tahmid.questionbankapp;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.annotation.NonNull;

@Entity(tableName = "bcs_questions")
public class BcsQuestion {

    @PrimaryKey
    @NonNull
    @ColumnInfo(name = "field1")
    public String id;

    @ColumnInfo(name = "field2")
    public String bcsYear;

    @ColumnInfo(name = "field3")
    public String question;

    @ColumnInfo(name = "field4")
    public String options;

    @ColumnInfo(name = "field5")
    public String answer;

    @ColumnInfo(name = "field6")
    public String explanation;

    public String getSafeAnswer() {
        if (answer == null || answer.trim().equalsIgnoreCase("NULL") || answer.isEmpty()) {
            return "";
        }
        return answer;
    }

    public String getSafeExplanation() {
        if (explanation == null || explanation.trim().equalsIgnoreCase("NULL") || explanation.isEmpty()) {
            return "";
        }
        return explanation;
    }
}
