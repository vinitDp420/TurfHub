package com.turfhub.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.turfhub.R;
import com.turfhub.models.Turf;
import java.util.List;

public class TurfAdapter extends RecyclerView.Adapter<TurfAdapter.TurfViewHolder> {

    private List<Turf> turfList;
    private OnTurfClickListener listener;

    public interface OnTurfClickListener {
        void onBookNowClick(Turf turf);
    }

    public TurfAdapter(List<Turf> turfList, OnTurfClickListener listener) {
        this.turfList = turfList;
        this.listener = listener;
    }

    public void updateData(List<Turf> newTurfs) {
        this.turfList = newTurfs;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public TurfViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.layout_turf_card, parent, false);
        return new TurfViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TurfViewHolder holder, int position) {
        Turf turf = turfList.get(position);
        holder.tvTurfName.setText(turf.getName());
        holder.tvTurfLocation.setText(turf.getLocation());
        holder.tvPrice.setText("₹" + turf.getPricePerHour() + "/hr");
        
        holder.btnBookNow.setOnClickListener(v -> {
            if (listener != null) {
                listener.onBookNowClick(turf);
            }
        });
    }

    @Override
    public int getItemCount() {
        return turfList == null ? 0 : turfList.size();
    }

    public static class TurfViewHolder extends RecyclerView.ViewHolder {
        ImageView ivTurfImage;
        TextView tvTurfName;
        TextView tvTurfLocation;
        TextView tvPrice;
        Button btnBookNow;

        public TurfViewHolder(@NonNull View itemView) {
            super(itemView);
            ivTurfImage = itemView.findViewById(R.id.ivTurfImage);
            tvTurfName = itemView.findViewById(R.id.tvTurfName);
            tvTurfLocation = itemView.findViewById(R.id.tvTurfLocation);
            tvPrice = itemView.findViewById(R.id.tvPrice);
            btnBookNow = itemView.findViewById(R.id.btnBookNow);
        }
    }
}
