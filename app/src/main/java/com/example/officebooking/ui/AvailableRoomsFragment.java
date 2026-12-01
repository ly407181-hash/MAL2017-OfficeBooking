package com.example.officebooking.ui;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.officebooking.R;
import com.example.officebooking.adapter.RoomAdapter;
import com.example.officebooking.data.MockData;
import java.util.Calendar;

public class AvailableRoomsFragment extends Fragment {
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_available_rooms, container, false);
        RecyclerView rv = v.findViewById(R.id.rvRooms);

        // 屏幕适配：横屏或平板显示 2 列
        int spanCount = 1;
        if (getResources().getConfiguration().orientation == android.content.res.Configuration.ORIENTATION_LANDSCAPE
                || getResources().getConfiguration().smallestScreenWidthDp >= 600) {
            spanCount = 2;
        }
        rv.setLayoutManager(new GridLayoutManager(getContext(), spanCount));

        RoomAdapter adapter = new RoomAdapter(MockData.getAvailableRooms(), room -> {
            Intent intent = new Intent(getActivity(), BookingRequestActivity.class);
            intent.putExtra("roomName", room.name);
            startActivity(intent);
        });
        rv.setAdapter(adapter);

        // --- 日期选择器 ---
        Button btnDate = v.findViewById(R.id.btnDate);
        btnDate.setOnClickListener(view -> {
            Calendar c = Calendar.getInstance();
            new DatePickerDialog(getContext(), (datePicker, year, month, dayOfMonth) -> {
                // month 是从 0 开始的，所以要 +1
                btnDate.setText(dayOfMonth + "/" + (month + 1) + "/" + year);
            }, c.get(Calendar.YEAR), c.get(Calendar.MONTH), c.get(Calendar.DAY_OF_MONTH)).show();
        });

        // --- 时间选择器 ---
        Button btnTime = v.findViewById(R.id.btnTime);
        btnTime.setOnClickListener(view -> {
            Calendar c = Calendar.getInstance();
            new TimePickerDialog(getContext(), (timePicker, hourOfDay, minute) -> {
                btnTime.setText(String.format("%02d:%02d", hourOfDay, minute));
            }, c.get(Calendar.HOUR_OF_DAY), c.get(Calendar.MINUTE), true).show();
        });

        return v;
    }
}