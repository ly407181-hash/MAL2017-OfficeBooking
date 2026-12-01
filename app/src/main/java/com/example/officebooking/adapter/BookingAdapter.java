package com.example.officebooking.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.example.officebooking.R;
import com.example.officebooking.model.Booking;
import com.google.android.material.button.MaterialButton;
import java.util.List;

public class BookingAdapter extends RecyclerView.Adapter<BookingAdapter.VH> {

    // 定义取消点击的接口
    public interface OnCancelClick {
        void onCancel(int position);
    }

    private final List<Booking> bookings;
    private final OnCancelClick listener;

    public BookingAdapter(List<Booking> bookings, OnCancelClick listener) {
        this.bookings = bookings;
        this.listener = listener;
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_booking, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH holder, int position) {
        Booking b = bookings.get(position);
        holder.tvRoom.setText(b.roomName);
        holder.tvDate.setText(b.date + " · " + b.time);
        holder.tvStatus.setText(b.status);

        int color = b.status.equals("Pending")
                ? ContextCompat.getColor(holder.itemView.getContext(), R.color.pending)
                : ContextCompat.getColor(holder.itemView.getContext(), R.color.vacant);
        holder.tvStatus.setTextColor(color);

        // 绑定取消按钮点击事件
        holder.btnCancel.setOnClickListener(v -> listener.onCancel(position));
    }

    @Override
    public int getItemCount() { return bookings.size(); }

    static class VH extends RecyclerView.ViewHolder {
        TextView tvRoom, tvDate, tvStatus;
        MaterialButton btnCancel;

        VH(@NonNull View itemView) {
            super(itemView);
            tvRoom = itemView.findViewById(R.id.tvBookingRoom);
            tvDate = itemView.findViewById(R.id.tvBookingDate);
            tvStatus = itemView.findViewById(R.id.tvBookingStatus);
            btnCancel = itemView.findViewById(R.id.btnCancelBooking);
        }
    }
}