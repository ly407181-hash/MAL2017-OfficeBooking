package com.example.officebooking.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.officebooking.R;
import com.example.officebooking.adapter.BookingAdapter;
import com.example.officebooking.data.MockData;
import com.example.officebooking.model.Booking;
import java.util.List;

public class MyBookingsFragment extends Fragment {
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_my_bookings, container, false);
        RecyclerView rv = v.findViewById(R.id.rvBookings);
        rv.setLayoutManager(new LinearLayoutManager(getContext()));

        // 获取数据
        List<Booking> bookingList = MockData.getMyBookings();

        // 初始化 Adapter 并处理点击事件
        BookingAdapter adapter = new BookingAdapter(bookingList, position -> {
            // HCI 原则：破坏性操作前弹出确认框（错误预防）
            new AlertDialog.Builder(requireContext())
                    .setTitle("Cancel Booking")
                    .setMessage("Are you sure you want to cancel this booking?")
                    .setPositiveButton("Yes", (dialog, which) -> {
                        bookingList.remove(position);
                        rv.getAdapter().notifyItemRemoved(position);
                        Toast.makeText(getContext(), "Booking Cancelled", Toast.LENGTH_SHORT).show();
                    })
                    .setNegativeButton("No", null)
                    .show();
        });

        rv.setAdapter(adapter);
        return v;
    }
}