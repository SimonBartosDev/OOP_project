package com.example.myapplication;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class StatsAdapter extends RecyclerView.Adapter<StatsAdapter.ViewHolder> {

    private ArrayList<CrewMember> crew;

    public StatsAdapter(ArrayList<CrewMember> crew) {
        this.crew = crew != null ? crew : new ArrayList<>();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_crew_stats, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        holder.bind(crew.get(position));
    }

    @Override
    public int getItemCount() {
        return crew.size();
    }

    public void updateData(ArrayList<CrewMember> newCrew) {
        this.crew = newCrew != null ? newCrew : new ArrayList<>();
        notifyDataSetChanged();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView ivIcon;
        TextView tvName, tvSpec, tvDetails;

        ViewHolder(View itemView) {
            super(itemView);
            ivIcon = itemView.findViewById(R.id.ivStatIcon);
            tvName = itemView.findViewById(R.id.tvStatName);
            tvSpec = itemView.findViewById(R.id.tvStatSpec);
            tvDetails = itemView.findViewById(R.id.tvStatDetails);
        }

        void bind(CrewMember cm) {
            tvName.setText(cm.getName());
            tvSpec.setText(cm.getSpecialization());
            tvDetails.setText(
                    "SKL:" + (cm.getSkill() + cm.getExperience()) + " XP:" + cm.getExperience() +
                    " HP:" + cm.getEnergy() + "/" + cm.getMaxEnergy() +
                    " | Missions:" + cm.missionsCompleted +
                    " Wins:" + cm.wins +
                    " Training:" + cm.trainingSessions
            );
            ivIcon.setImageResource(getIconRes(cm.getSpecialization()));
        }

        int getIconRes(String spec) {
            switch (spec) {
                case "Engineer": return R.drawable.ic_engineer;
                case "Medic": return R.drawable.ic_medic;
                case "Scientist": return R.drawable.ic_scientist;
                case "Soldier": return R.drawable.ic_soldier;
                default: return R.drawable.ic_pilot;
            }
        }
    }
}
