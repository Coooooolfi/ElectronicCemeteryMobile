package com.example.electroniccemetery.adapters;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

import com.example.electroniccemetery.R;
import com.example.electroniccemetery.models.Cemetery;

public class CemeteryAdapter extends RecyclerView.Adapter<CemeteryAdapter.ViewHolder> {

    private List<Cemetery> cemeteryList;
    private OnCemeteryClickListener listener;

    public interface OnCemeteryClickListener {
        void onCemeteryClick(Cemetery cemetery);
    }

    public CemeteryAdapter(List<Cemetery> cemeteryList, OnCemeteryClickListener listener) {
        this.cemeteryList = cemeteryList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_cemetery, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Cemetery cemetery = cemeteryList.get(position);

        holder.nameTextView.setText(cemetery.getName());
        holder.addressTextView.setText(cemetery.getAddress());

        holder.cardView.setOnClickListener(v -> {
            Log.d("CLICK_DEBUG", "Clicked cemetery ID: " + cemetery.getId()); // для отладки
            listener.onCemeteryClick(cemetery);
        });
    }

    @Override
    public int getItemCount() {
        return cemeteryList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        public CardView cardView;
        public TextView nameTextView;
        public TextView addressTextView;

        public ViewHolder(View view) {
            super(view);
            cardView = view.findViewById(R.id.cemeteryCard);
            nameTextView = view.findViewById(R.id.cemeteryName);
            addressTextView = view.findViewById(R.id.cemeteryAddress);
        }
    }
}