package com.tahmid.questionbankapp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class YearAdapter extends RecyclerView.Adapter<YearAdapter.YearViewHolder> {

    private final List<Integer> years;
    private final OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(int year);
    }

    public YearAdapter(List<Integer> years, OnItemClickListener listener) {
        this.years = years;
        this.listener = listener;
    }

    @NonNull
    @Override
    public YearViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_year, parent, false);
        return new YearViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull YearViewHolder holder, int position) {
        int year = years.get(position);
        holder.textYear.setText(year + "th BCS");

        int remainder = position % 4;
        switch (remainder) {
            case 0:
                holder.cardContainer.setBackgroundResource(R.drawable.card_gradient_1);
                break;
            case 1:
                holder.cardContainer.setBackgroundResource(R.drawable.card_gradient_2);
                break;
            case 2:
                holder.cardContainer.setBackgroundResource(R.drawable.card_gradient_3);
                break;
            case 3:
                holder.cardContainer.setBackgroundResource(R.drawable.card_gradient_4);
                break;
        }

        holder.itemView.setOnClickListener(v -> listener.onItemClick(year));
    }

    @Override
    public int getItemCount() {
        return years.size();
    }

    static class YearViewHolder extends RecyclerView.ViewHolder {
        TextView textYear;
        View cardContainer;

        public YearViewHolder(@NonNull View itemView) {
            super(itemView);
            textYear = itemView.findViewById(R.id.textYearTitle);
            cardContainer = itemView.findViewById(R.id.cardContainer);
        }
    }
}