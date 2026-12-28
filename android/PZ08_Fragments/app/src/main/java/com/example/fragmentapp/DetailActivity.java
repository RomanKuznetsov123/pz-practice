package com.example.fragmentapp;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

public class DetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        // Отдельная Activity для портретного режима: показывает выбранный элемент
        if (savedInstanceState == null) {
            String selectedItem = getIntent().getStringExtra("selectedItem");

            getSupportFragmentManager()
                    .beginTransaction()
                    .add(R.id.detailFragmentContainer, DetailFragment.newInstance(selectedItem))
                    .commit();
        }
    }
}
