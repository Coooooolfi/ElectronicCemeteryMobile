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
import com.example.electroniccemetery.models.Section;

public class SectionAdapter extends RecyclerView.Adapter<SectionAdapter.ViewHolder> {

    private List<Section> sectionList;
    private OnSectionClickListener listener;

    public interface OnSectionClickListener {
        void onSectionClick(Section section);
    }

    public SectionAdapter(List<Section> sectionList, OnSectionClickListener listener) {
        this.sectionList = sectionList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_section, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Section section = sectionList.get(position);
        holder.sectionNumber.setText("Сектор " + section.getNumber());

        holder.cardView.setOnClickListener(v -> listener.onSectionClick(section));
    }

    @Override
    public int getItemCount() {
        return sectionList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        public CardView cardView;
        public TextView sectionNumber;

        public ViewHolder(View view) {
            super(view);
            cardView = view.findViewById(R.id.sectionCard);
            sectionNumber = view.findViewById(R.id.sectionNumber);
        }
    }
}