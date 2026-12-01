package com.example.officebooking.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.officebooking.R;
import com.example.officebooking.model.Room;
import com.google.android.material.button.MaterialButton;
import java.util.List;

public class RoomAdapter extends RecyclerView.Adapter<RoomAdapter.VH> {

    public interface OnRequestClick { void onRequest(Room room); }

    private final List<Room> rooms;
    private final OnRequestClick listener;

    public RoomAdapter(List<Room> rooms, OnRequestClick listener) {
        this.rooms = rooms;
        this.listener = listener;
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_room, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH holder, int position) {
        Room r = rooms.get(position);
        holder.tvName.setText(r.name);
        holder.tvType.setText(r.type);
        holder.btnRequest.setOnClickListener(v -> listener.onRequest(r));
    }

    @Override
    public int getItemCount() { return rooms.size(); }

    static class VH extends RecyclerView.ViewHolder {
        TextView tvName, tvType;
        MaterialButton btnRequest;
        VH(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvRoomName);
            tvType = itemView.findViewById(R.id.tvRoomType);
            btnRequest = itemView.findViewById(R.id.btnRequest);
        }
    }
}