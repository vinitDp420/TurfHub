package com.turfhub.adapters;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import com.turfhub.R;
import java.util.List;

public class DateAdapter extends RecyclerView.Adapter<DateAdapter.DateViewHolder> {

    private List<String> days;
    private List<String> dates;
    private int selectedPosition = 0;

    public DateAdapter(List<String> days, List<String> dates) {
        this.days = days;
        this.dates = dates;
    }

    @NonNull
    @Override
    public DateViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.layout_date_item, parent, false);
        return new DateViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull DateViewHolder holder, int position) {
        holder.tvDay.setText(days.get(position));
        holder.tvDate.setText(dates.get(position));

        if (position == selectedPosition) {
            holder.cardDate.setCardBackgroundColor(Color.parseColor("#0d631b")); // Primary
            holder.tvDay.setTextColor(Color.WHITE);
            holder.tvDate.setTextColor(Color.WHITE);
        } else {
            holder.cardDate.setCardBackgroundColor(Color.parseColor("#f1f5eb")); // Surface Low
            holder.tvDay.setTextColor(Color.parseColor("#40493d"));
            holder.tvDate.setTextColor(Color.parseColor("#181d17"));
        }

        holder.cardDate.setOnClickListener(v -> {
            int oldPosition = selectedPosition;
            selectedPosition = holder.getAdapterPosition();
            notifyItemChanged(oldPosition);
            notifyItemChanged(selectedPosition);
        });
    }

    @Override
    public int getItemCount() {
        return dates.size();
    }

    public static class DateViewHolder extends RecyclerView.ViewHolder {
        CardView cardDate;
        TextView tvDay;
        TextView tvDate;

        public DateViewHolder(@NonNull View itemView) {
            super(itemView);
            cardDate = itemView.findViewById(R.id.cardDate);
            tvDay = itemView.findViewById(R.id.tvDay);
            tvDate = itemView.findViewById(R.id.tvDate);
        }
    }
}
