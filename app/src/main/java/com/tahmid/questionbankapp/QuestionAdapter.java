package com.tahmid.questionbankapp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class QuestionAdapter extends RecyclerView.Adapter<QuestionAdapter.QuestionViewHolder> {

    private final List<BcsQuestion> questions;
    private final int bcsYear;

    public QuestionAdapter(List<BcsQuestion> questions, int bcsYear) {
        this.questions = questions;
        this.bcsYear = bcsYear;
    }

    @NonNull
    @Override
    public QuestionViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_question, parent, false);
        return new QuestionViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull QuestionViewHolder holder, int position) {
        BcsQuestion item = questions.get(position);

        holder.textQuestion.setText(item.question);
        holder.textTag.setText("BCS " + bcsYear + "th Prili");

        if (item.options != null && !item.options.isEmpty()) {
            String rawOptions = item.options.trim();
            String regex = "(?=[(]?[ক-ঘa-d][)]|[ক-ঘa-d]\\))";
            String[] parts = rawOptions.split(regex);

            holder.opt1.setText(""); holder.opt2.setText("");
            holder.opt3.setText(""); holder.opt4.setText("");

            for (String part : parts) {
                String clean = part.trim();
                if (clean.endsWith("(") || clean.endsWith(",")) {
                    clean = clean.substring(0, clean.length() - 1).trim();
                }
                if (clean.isEmpty()) continue;

                if (clean.matches("^[(]?([কa])[)].*") || clean.startsWith("ক)") || clean.startsWith("a)")) {
                    holder.opt1.setText(clean);
                } else if (clean.matches("^[(]?([খb])[)].*") || clean.startsWith("খ)") || clean.startsWith("b)")) {
                    holder.opt2.setText(clean);
                } else if (clean.matches("^[(]?([গc])[)].*") || clean.startsWith("গ)") || clean.startsWith("c)")) {
                    holder.opt3.setText(clean);
                } else if (clean.matches("^[(]?([ঘd])[)].*") || clean.startsWith("ঘ)") || clean.startsWith("d)")) {
                    holder.opt4.setText(clean);
                }
            }
        }

        if (item.answer != null && !item.answer.isEmpty()) {

            if (item.answer.toLowerCase().startsWith("answer:")) {
                holder.textAnswer.setText(item.answer);
            } else {
                holder.textAnswer.setText("সঠিক উত্তর: " + item.answer);
            }

            if (item.explanation != null && !item.explanation.trim().equalsIgnoreCase("NULL") && !item.explanation.isEmpty()) {
                holder.textExplanation.setText(item.explanation);
                holder.textExplanation.setVisibility(View.VISIBLE);
            } else {

                holder.textExplanation.setVisibility(View.GONE);
            }

            holder.layoutExplanation.setVisibility(View.GONE);
            holder.btnShowAnswer.setVisibility(View.VISIBLE);
            holder.btnShowAnswer.setText("See Answer & Explanation");

            holder.btnShowAnswer.setOnClickListener(v -> {
                if (holder.layoutExplanation.getVisibility() == View.GONE) {
                    holder.layoutExplanation.setVisibility(View.VISIBLE);
                    holder.btnShowAnswer.setText("Hide Answer");
                } else {
                    holder.layoutExplanation.setVisibility(View.GONE);
                    holder.btnShowAnswer.setText("See Answer & Explanation");
                }
            });

        } else {
            holder.btnShowAnswer.setVisibility(View.GONE);
            holder.layoutExplanation.setVisibility(View.GONE);
        }
    }

    @Override
    public int getItemCount() {
        return questions.size();
    }

    static class QuestionViewHolder extends RecyclerView.ViewHolder {
        TextView textQuestion, opt1, opt2, opt3, opt4, textTag, textAnswer, textExplanation;
        LinearLayout layoutExplanation;
        Button btnShowAnswer;

        public QuestionViewHolder(@NonNull View itemView) {
            super(itemView);
            textQuestion = itemView.findViewById(R.id.textQuestion);
            opt1 = itemView.findViewById(R.id.option1);
            opt2 = itemView.findViewById(R.id.option2);
            opt3 = itemView.findViewById(R.id.option3);
            opt4 = itemView.findViewById(R.id.option4);
            textTag = itemView.findViewById(R.id.textTag);
            textAnswer = itemView.findViewById(R.id.textCorrectAnswer);
            textExplanation = itemView.findViewById(R.id.textExplanation);
            layoutExplanation = itemView.findViewById(R.id.layoutExplanation);
            btnShowAnswer = itemView.findViewById(R.id.btnShowAnswer);
        }
    }
}