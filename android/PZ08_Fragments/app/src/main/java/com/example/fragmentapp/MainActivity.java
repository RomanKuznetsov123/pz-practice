package com.example.fragmentapp;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity
        implements ListFragment.OnFragmentSendDataListener {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    // Fragment -> MainActivity -> DetailFragment (альбом) или DetailActivity (портрет)
    @Override
    public void onSendData(String selectedItem) {
        DetailFragment detailFragment = (DetailFragment) getSupportFragmentManager()
                .findFragmentById(R.id.detailFragment);

        if (detailFragment != null) {
            // Альбомная ориентация: оба фрагмента на экране
            detailFragment.setSelectedItem(selectedItem);
        } else {
            // Портретная ориентация: открываем отдельную Activity
            Intent intent = new Intent(this, DetailActivity.class);
            intent.putExtra("selectedItem", selectedItem);
            startActivity(intent);
        }
    }
}
