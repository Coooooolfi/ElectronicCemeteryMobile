package com.example.electroniccemetery.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import android.util.Log;

import com.example.electroniccemetery.R;
import com.example.electroniccemetery.models.Deceased;

public class DeceasedAdapter extends RecyclerView.Adapter<DeceasedAdapter.ViewHolder> {

    private List<Deceased> deceasedList;
    private OnDeceasedClickListener listener;

    public interface OnDeceasedClickListener {
        void onDeceasedClick(Deceased deceased);
    }
    public DeceasedAdapter(List<Deceased> deceasedList, OnDeceasedClickListener listener) {
        this.deceasedList = deceasedList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_deceased, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Deceased deceased = deceasedList.get(position);

        holder.fullName.setText(deceased.getFullName());
        holder.yearsOfLife.setText(deceased.getYearsOfLife());
        holder.description.setText(deceased.getDescription());

        holder.cardView.setOnClickListener(v -> listener.onDeceasedClick(deceased));

        Log.d("ADAPTER_DEBUG", "Setting: " + deceased.getFullName() + " | " +
                deceased.getYearsOfLife() + " | " + deceased.getDescription());
    }

    @Override
    public int getItemCount() {
        return deceasedList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        public CardView cardView;
        public TextView fullName;
        public TextView yearsOfLife;
        public TextView description;

        public ViewHolder(View view) {
            super(view);
            cardView = view.findViewById(R.id.deceasedCard);
            fullName = view.findViewById(R.id.fullName);
            yearsOfLife = view.findViewById(R.id.yearsOfLife);
            description = view.findViewById(R.id.description);
        }
    }
}