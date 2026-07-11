package com.turfhub.adapters;

import android.graphics.Color;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import com.turfhub.R;
import com.turfhub.models.Booking;
import java.util.List;

public class BookingAdapter extends RecyclerView.Adapter<BookingAdapter.BookingViewHolder> {

    private List<Booking> bookings;

    public BookingAdapter(List<Booking> bookings) {
        this.bookings = bookings;
    }

    public void setBookings(List<Booking> bookings) {
        this.bookings = bookings;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public BookingViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.layout_booking_item, parent, false);
        return new BookingViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull BookingViewHolder holder, int position) {
        Booking booking = bookings.get(position);

        // Mock Turf Name based on ID
        if (booking.getTurfId().equals("t1")) {
            holder.tvTurfName.setText("Wembley Arena - Pitch A");
            holder.tvCourtType.setText("Court 04 • 5-a-side");
            holder.tvDateTime.setText("Sat, Oct 14 • 18:00 - 19:00");
        } else {
            holder.tvTurfName.setText("Elite Sports Hub");
            holder.tvCourtType.setText("Court 12 • Tennis");
            holder.tvDateTime.setText("Mon, Oct 16 • 08:00 - 09:30");
        }

        holder.tvStatus.setText(booking.getStatus());

        if (booking.getStatus().equals("CONFIRMED")) {
            holder.tvStatus.setTextColor(Color.parseColor("#0d631b"));
            holder.tvStatus.setBackgroundColor(Color.parseColor("#bdefbe"));
            holder.cardView.setAlpha(1.0f);
            holder.ivTurfImage.clearColorFilter();
            holder.llActions.setVisibility(View.VISIBLE);
            holder.btnPrimaryAction.setText("Get Directions");
            holder.btnPrimaryAction.setIconResource(android.R.drawable.ic_menu_directions);
            holder.btnPrimaryAction.setOnClickListener(v -> {
                String uri = "geo:0,0?q=" + holder.tvTurfName.getText().toString();
                android.content.Intent intent = new android.content.Intent(android.content.Intent.ACTION_VIEW, android.net.Uri.parse(uri));
                intent.setPackage("com.google.android.apps.maps");
                if (intent.resolveActivity(v.getContext().getPackageManager()) != null) {
                    v.getContext().startActivity(intent);
                } else {
                    v.getContext().startActivity(new android.content.Intent(android.content.Intent.ACTION_VIEW, android.net.Uri.parse(uri)));
                }
            });
            holder.btnSecondaryAction.setVisibility(View.VISIBLE);
        } else if (booking.getStatus().equals("COMPLETED")) {
            holder.tvStatus.setTextColor(Color.parseColor("#40493d"));
            holder.tvStatus.setBackgroundColor(Color.parseColor("#e0e4da"));
            holder.cardView.setAlpha(0.8f);
            ColorMatrix matrix = new ColorMatrix();
            matrix.setSaturation(0);
            holder.ivTurfImage.setColorFilter(new ColorMatrixColorFilter(matrix));
            holder.llActions.setVisibility(View.VISIBLE);
            holder.btnPrimaryAction.setText("Rebook Again");
            holder.btnPrimaryAction.setIconResource(0);
            holder.btnSecondaryAction.setVisibility(View.GONE);
        } else if (booking.getStatus().equals("CANCELLED")) {
            holder.tvStatus.setTextColor(Color.parseColor("#93000a"));
            holder.tvStatus.setBackgroundColor(Color.parseColor("#ffdad6"));
            holder.cardView.setAlpha(0.7f);
            ColorMatrix matrix = new ColorMatrix();
            matrix.setSaturation(0);
            holder.ivTurfImage.setColorFilter(new ColorMatrixColorFilter(matrix));
            holder.llActions.setVisibility(View.GONE);
        }
    }

    @Override
    public int getItemCount() {
        return bookings.size();
    }

    public static class BookingViewHolder extends RecyclerView.ViewHolder {
        MaterialCardView cardView;
        ImageView ivTurfImage;
        TextView tvTurfName;
        TextView tvStatus;
        TextView tvCourtType;
        TextView tvDateTime;
        LinearLayout llActions;
        MaterialButton btnPrimaryAction;
        MaterialButton btnSecondaryAction;

        public BookingViewHolder(@NonNull View itemView) {
            super(itemView);
            cardView = (MaterialCardView) itemView;
            ivTurfImage = itemView.findViewById(R.id.ivTurfImage);
            tvTurfName = itemView.findViewById(R.id.tvTurfName);
            tvStatus = itemView.findViewById(R.id.tvStatus);
            tvCourtType = itemView.findViewById(R.id.tvCourtType);
            tvDateTime = itemView.findViewById(R.id.tvDateTime);
            llActions = itemView.findViewById(R.id.llActions);
            btnPrimaryAction = itemView.findViewById(R.id.btnPrimaryAction);
            btnSecondaryAction = itemView.findViewById(R.id.btnSecondaryAction);
        }
    }
}
