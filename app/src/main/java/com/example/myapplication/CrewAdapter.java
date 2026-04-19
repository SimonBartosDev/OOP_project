package com.example.myapplication;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class CrewAdapter extends RecyclerView.Adapter<CrewAdapter.ViewHolder> {

    private ArrayList<CrewMember> crew;
    private ArrayList<CrewMember> selected;
    private boolean selectable;
    private OnCrewClickListener listener;

    public interface OnCrewClickListener {
        void onCrewClick(CrewMember cm);
    }

    public CrewAdapter(ArrayList<CrewMember> crew, boolean selectable, OnCrewClickListener listener) {
        this.crew = crew != null ? crew : new ArrayList<>();
        this.selected = new ArrayList<>();
        this.selectable = selectable;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_crew, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        CrewMember cm = crew.get(position);
        holder.bind(cm, selectable, selected, listener);
    }

    @Override
    public int getItemCount() {
        return crew.size();
    }

    public void updateData(ArrayList<CrewMember> newCrew) {
        this.crew = newCrew != null ? newCrew : new ArrayList<>();
        this.selected.clear();
        notifyDataSetChanged();
    }

    public ArrayList<CrewMember> getSelected() {
        return selected;
    }

    public void clearSelection() {
        selected.clear();
        notifyDataSetChanged();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView ivIcon;
        TextView tvName;
        TextView tvSpecialization;
        TextView tvStats;
        ProgressBar pbEnergy;
        CheckBox checkBox;

        ViewHolder(View itemView) {
            super(itemView);
            ivIcon = itemView.findViewById(R.id.ivCrewIcon);
            tvName = itemView.findViewById(R.id.tvCrewName);
            tvSpecialization = itemView.findViewById(R.id.tvCrewSpec);
            tvStats = itemView.findViewById(R.id.tvCrewStats);
            pbEnergy = itemView.findViewById(R.id.pbCrewEnergy);
            checkBox = itemView.findViewById(R.id.cbCrew);
        }

        void bind(CrewMember cm, boolean selectable, ArrayList<CrewMember> selected, OnCrewClickListener listener) {
            tvName.setText(cm.getName());
            tvSpecialization.setText(cm.getSpecialization());
            tvStats.setText("SKL:" + (cm.getSkill() + cm.getExperience()) + " RES:" + cm.getResilience() + " XP:" + cm.getExperience() + " HP:" + cm.getEnergy() + "/" + cm.getMaxEnergy());
            pbEnergy.setMax(cm.getMaxEnergy());
            pbEnergy.setProgress(cm.getEnergy());

            ivIcon.setImageResource(getIconRes(cm.getSpecialization()));

            checkBox.setVisibility(selectable ? View.VISIBLE : View.GONE);
            checkBox.setOnCheckedChangeListener(null);
            checkBox.setChecked(selected.contains(cm));

            if (selectable) {
                checkBox.setOnCheckedChangeListener((btn, checked) -> {
                    if (checked) {
                        if (!selected.contains(cm)) selected.add(cm);
                    } else {
                        selected.remove(cm);
                    }
                });
            }

            itemView.setOnClickListener(v -> {
                if (listener != null) listener.onCrewClick(cm);
            });
        }

        int getIconRes(String spec) {
            switch (spec) {
                case "Pilot": return R.drawable.ic_pilot;
                case "Engineer": return R.drawable.ic_engineer;
                case "Medic": return R.drawable.ic_medic;
                case "Scientist": return R.drawable.ic_scientist;
                case "Soldier": return R.drawable.ic_soldier;
                default: return R.drawable.ic_pilot;
            }
        }
    }
}
