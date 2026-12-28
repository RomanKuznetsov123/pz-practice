package com.example.listsapp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class StateAdapter extends RecyclerView.Adapter<StateAdapter.ViewHolder> {

    // Свой интерфейс-слушатель: у RecyclerView нет встроенного обработчика нажатий
    public interface OnStateClickListener {
        void onStateClick(State state, int position);
    }

    private final List<State> states;
    private final OnStateClickListener onClickListener;

    public StateAdapter(List<State> states, OnStateClickListener onClickListener) {
        this.states = states;
        this.onClickListener = onClickListener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_state, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        State state = states.get(position);
        holder.name.setText(state.getName());
        holder.capital.setText("Столица: " + state.getCapital());
        holder.flag.setImageResource(state.getFlagResource());

        // Нажатие на весь элемент списка
        holder.itemView.setOnClickListener(v -> {
            if (onClickListener != null) {
                onClickListener.onStateClick(state, holder.getAdapterPosition());
            }
        });
    }

    @Override
    public int getItemCount() {
        return states.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        final ImageView flag;
        final TextView name;
        final TextView capital;

        ViewHolder(View view) {
            super(view);
            flag = view.findViewById(R.id.flagImage);
            name = view.findViewById(R.id.stateName);
            capital = view.findViewById(R.id.stateCapital);
        }
    }
}
