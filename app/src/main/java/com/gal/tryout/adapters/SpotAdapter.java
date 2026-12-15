package com.gal.tryout.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.gal.tryout.R;
import com.gal.tryout.models.Spot;

import java.util.List;

public class SpotAdapter extends RecyclerView.Adapter<SpotAdapter.SpotViewHolder> {

    private List<Spot> spotList;
    private OnSpotClickListener listener;

    public interface OnSpotClickListener {
        void onSpotClick(Spot spot);
    }

    public SpotAdapter(List<Spot> spotList, OnSpotClickListener listener) {
        this.spotList = spotList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public SpotViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_spot, parent, false);
        return new SpotViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SpotViewHolder holder, int position) {
        Spot spot = spotList.get(position);
        holder.tvSpotName.setText(spot.getName());
        holder.tvCity.setText(spot.getCity());
        holder.tvWindSpeed.setText(spot.getWindSpeed() + " קשר (משבים " + spot.getWindGusts() + ")");
        holder.tvWindDirection.setText("כיוון: " + spot.getWindDirection());
        holder.tvCondition.setText(spot.getConditionStatus());

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onSpotClick(spot);
            }
        });
    }

    @Override
    public int getItemCount() {
        return spotList.size();
    }

    static class SpotViewHolder extends RecyclerView.ViewHolder {
        TextView tvSpotName, tvCity, tvWindSpeed, tvWindDirection, tvCondition;

        public SpotViewHolder(@NonNull View itemView) {
            super(itemView);
            tvSpotName = itemView.findViewById(R.id.tvSpotName);
            tvCity = itemView.findViewById(R.id.tvCity);
            tvWindSpeed = itemView.findViewById(R.id.tvWindSpeed);
            tvWindDirection = itemView.findViewById(R.id.tvWindDirection);
            tvCondition = itemView.findViewById(R.id.tvCondition);
        }
    }
}
