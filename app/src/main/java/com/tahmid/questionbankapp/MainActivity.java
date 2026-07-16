package com.tahmid.questionbankapp;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        RecyclerView rv = findViewById(R.id.recyclerViewYears);
        rv.setLayoutManager(new GridLayoutManager(this, 2));

        List<Integer> years = new ArrayList<>();
        for (int i = 50; i >= 10; i--) years.add(i);

        YearAdapter adapter = new YearAdapter(years, year -> {
            Intent intent = new Intent(MainActivity.this, QuestionActivity.class);
            intent.putExtra("YEAR", year);
            startActivity(intent);
        });
        rv.setAdapter(adapter);
    }
    @Override
    public void onBackPressed() {
        androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(this);
        android.view.View view = getLayoutInflater().inflate(R.layout.dialog_exit, null);
        builder.setView(view);

        final androidx.appcompat.app.AlertDialog dialog = builder.create();

        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawable(new android.graphics.drawable.ColorDrawable(0));
        }

        view.findViewById(R.id.btnExit).setOnClickListener(v -> {
            finishAffinity();
        });

        view.findViewById(R.id.btnCancel).setOnClickListener(v -> {
            dialog.dismiss();
        });

        dialog.show();
    }
}