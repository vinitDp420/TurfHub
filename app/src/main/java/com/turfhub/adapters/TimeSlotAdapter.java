package com.turfhub.adapters;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.card.MaterialCardView;
import com.turfhub.R;
import com.turfhub.models.Slot;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class TimeSlotAdapter extends RecyclerView.Adapter<TimeSlotAdapter.SlotViewHolder> {

    private List<Slot> slots;
    private double turfPrice;
    private Set<Integer> selectedPositions = new HashSet<>();
    private OnSlotSelectionChangeListener listener;

    public interface OnSlotSelectionChangeListener {
        void onSelectionChanged(int selectedCount, double totalPrice);
    }

    public TimeSlotAdapter(List<Slot> slots, double turfPrice, OnSlotSelectionChangeListener listener) {
        this.slots = slots;
        this.turfPrice = turfPrice;
        this.listener = listener;
    }

    @NonNull
    @Override
    public SlotViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.layout_time_slot_item, parent, false);
        return new SlotViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SlotViewHolder holder, int position) {
        Slot slot = slots.get(position);
        holder.tvTime.setText(slot.getStartTime());
        holder.tvPrice.setText("₹" + turfPrice);

        if (slot.isBooked()) {
            holder.cardSlot.setCardBackgroundColor(Color.parseColor("#e0e4da"));
            holder.cardSlot.setStrokeColor(Color.parseColor("#bfcaba"));
            holder.tvTime.setTextColor(Color.parseColor("#40493d"));
            holder.tvPrice.setText("Booked");
            holder.tvPrice.setTextColor(Color.parseColor("#707a6c"));
            holder.itemView.setAlpha(0.5f);
            holder.itemView.setEnabled(false);
        } else {
            holder.itemView.setAlpha(1.0f);
            holder.itemView.setEnabled(true);
            if (selectedPositions.contains(position)) {
                holder.cardSlot.setCardBackgroundColor(Color.parseColor("#0d631b"));
                holder.cardSlot.setStrokeColor(Color.parseColor("#0d631b"));
                holder.tvTime.setTextColor(Color.WHITE);
                holder.tvPrice.setTextColor(Color.WHITE);
            } else {
                holder.cardSlot.setCardBackgroundColor(Color.parseColor("#f1f5eb"));
                holder.cardSlot.setStrokeColor(Color.parseColor("#bfcaba"));
                holder.tvTime.setTextColor(Color.parseColor("#181d17"));
                holder.tvPrice.setTextColor(Color.parseColor("#0d631b"));
            }
        }

        holder.itemView.setOnClickListener(v -> {
            if (slot.isBooked()) return;
            
            if (selectedPositions.contains(position)) {
                selectedPositions.remove(position);
            } else {
                selectedPositions.add(position);
            }
            notifyItemChanged(position);
            
            if (listener != null) {
                listener.onSelectionChanged(selectedPositions.size(), selectedPositions.size() * turfPrice);
            }
        });
    }

    @Override
    public int getItemCount() {
        return slots.size();
    }

    public static class SlotViewHolder extends RecyclerView.ViewHolder {
        MaterialCardView cardSlot;
        TextView tvTime;
        TextView tvPrice;

        public SlotViewHolder(@NonNull View itemView) {
            super(itemView);
            cardSlot = itemView.findViewById(R.id.cardSlot);
            tvTime = itemView.findViewById(R.id.tvTime);
            tvPrice = itemView.findViewById(R.id.tvPrice);
        }
    }
}
