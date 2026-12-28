package com.example.fragmentapp;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class ListFragment extends Fragment {

    // Фрагменты не общаются напрямую - общение идёт через Activity,
    // поэтому определяем интерфейс-слушатель
    public interface OnFragmentSendDataListener {
        void onSendData(String selectedItem);
    }

    private OnFragmentSendDataListener fragmentSendDataListener;

    private final String[] items = {"Москва", "Париж", "Берлин", "Рим", "Мадрид", "Лондон"};

    // Прикрепляемся к Activity и получаем слушатель
    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        try {
            fragmentSendDataListener = (OnFragmentSendDataListener) context;
        } catch (ClassCastException e) {
            throw new ClassCastException(context.toString()
                    + " должен реализовывать OnFragmentSendDataListener");
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_list, container, false);

        ListView listView = view.findViewById(R.id.listView);
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                requireContext(),
                android.R.layout.simple_list_item_1,
                items);
        listView.setAdapter(adapter);

        // При выборе элемента отправляем данные в Activity
        listView.setOnItemClickListener((AdapterView<?> parent, View v, int position, long id) ->
                fragmentSendDataListener.onSendData(items[position]));

        return view;
    }
}
