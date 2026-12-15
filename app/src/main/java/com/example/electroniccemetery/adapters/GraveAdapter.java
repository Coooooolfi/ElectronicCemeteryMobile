package com.example.electroniccemetery.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

import com.example.electroniccemetery.R;
import com.example.electroniccemetery.models.Grave;
public class GraveAdapter extends RecyclerView.Adapter<GraveAdapter.ViewHolder> {

    private List<Grave> graveList;
    private OnGraveClickListener listener;

    public interface OnGraveClickListener {
        void onGraveClick(Grave grave);
    }

    public GraveAdapter(List<Grave> graveList, OnGraveClickListener listener) {
        this.graveList = graveList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_grave, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Grave grave = graveList.get(position);
        holder.graveNumber.setText("Захоронение " + grave.getNumber());

        holder.cardView.setOnClickListener(v -> listener.onGraveClick(grave));
    }

    @Override
    public int getItemCount() {
        return graveList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        public CardView cardView;
        public TextView graveNumber;

        public ViewHolder(View view) {
            super(view);
            cardView = view.findViewById(R.id.graveCard);
            graveNumber = view.findViewById(R.id.graveNumber);
        }
    }
}