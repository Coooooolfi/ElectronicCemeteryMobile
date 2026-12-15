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
import com.example.electroniccemetery.models.Plot;

public class PlotAdapter extends RecyclerView.Adapter<PlotAdapter.ViewHolder> {

    private List<Plot> plotList;
    private OnPlotClickListener listener;

    public interface OnPlotClickListener {
        void onPlotClick(Plot plot);
    }

    public PlotAdapter(List<Plot> plotList, OnPlotClickListener listener) {
        this.plotList = plotList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_plot, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Plot plot = plotList.get(position);
        holder.plotNumber.setText("Участок " + plot.getNumber());

        holder.cardView.setOnClickListener(v -> listener.onPlotClick(plot));
    }

    @Override
    public int getItemCount() {
        return plotList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        public CardView cardView;
        public TextView plotNumber;

        public ViewHolder(View view) {
            super(view);
            cardView = view.findViewById(R.id.plotCard);
            plotNumber = view.findViewById(R.id.plotNumber);
        }
    }
}