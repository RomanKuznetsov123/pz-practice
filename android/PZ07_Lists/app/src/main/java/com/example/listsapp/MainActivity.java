package com.example.listsapp;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity implements StateAdapter.OnStateClickListener {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        RecyclerView recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(new StateAdapter(setInitialData(), this));
    }

    private List<State> setInitialData() {
        List<State> states = new ArrayList<>();
        states.add(new State("Россия", "Москва", R.drawable.flag_ru));
        states.add(new State("Франция", "Париж", R.drawable.flag_fr));
        states.add(new State("Германия", "Берлин", R.drawable.flag_de));
        states.add(new State("Италия", "Рим", R.drawable.flag_it));
        return states;
    }

    // Реакция на нажатие по элементу списка
    @Override
    public void onStateClick(State state, int position) {
        Toast.makeText(this,
                "Выбрана страна: " + state.getName() + " (позиция " + position + ")",
                Toast.LENGTH_SHORT).show();
    }
}
