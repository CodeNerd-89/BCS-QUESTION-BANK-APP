package com.tahmid.questionbankapp;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class QuestionActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_question);

        if (getSupportActionBar() != null) getSupportActionBar().hide();

        int year = getIntent().getIntExtra("YEAR", 10);

        TextView textHeaderYear = findViewById(R.id.textHeaderYear);
        textHeaderYear.setText(year + "th BCS Preli");

        ImageView btnBack = findViewById(R.id.btnBack);
        btnBack.setOnClickListener(v -> finish());

        RecyclerView rv = findViewById(R.id.recyclerViewQuestions);
        rv.setLayoutManager(new LinearLayoutManager(this));

        AppDatabase db = AppDatabase.getInstance(this);
        List<BcsQuestion> questionList = db.questionDao().getQuestionsByYear(String.valueOf(year));

        QuestionAdapter adapter = new QuestionAdapter(questionList, year);
        rv.setAdapter(adapter);
    }
}