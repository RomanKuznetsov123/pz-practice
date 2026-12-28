package com.example.fragmentapp;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class DetailFragment extends Fragment {

    private TextView detailText;

    // Создание фрагмента с переданным значением через arguments
    public static DetailFragment newInstance(String item) {
        DetailFragment fragment = new DetailFragment();
        Bundle args = new Bundle();
        args.putString("item", item);
        fragment.setArguments(args);
        return fragment;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_detail, container, false);
        detailText = view.findViewById(R.id.detailText);

        if (getArguments() != null) {
            detailText.setText(getArguments().getString("item"));
        }

        return view;
    }

    // Метод для обновления текста из Activity
    public void setSelectedItem(String item) {
        if (detailText != null) {
            detailText.setText(item);
        }
    }
}
