package com.example.officebooking.ui;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.officebooking.R;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.snackbar.Snackbar;

public class BookingRequestActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_booking_request);

        String roomName = getIntent().getStringExtra("roomName");
        TextView tvRoom = findViewById(R.id.tvRoom);
        if (roomName != null) tvRoom.setText(roomName);

        MaterialButton btnSubmit = findViewById(R.id.btnSubmit);
        btnSubmit.setOnClickListener(v -> {
            Snackbar.make(v, "Request submitted. Awaiting manager approval.",
                    Snackbar.LENGTH_LONG).show();
            btnSubmit.postDelayed(this::finish, 1200);
        });
    }
}