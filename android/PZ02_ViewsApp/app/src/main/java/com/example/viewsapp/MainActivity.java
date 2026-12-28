package com.example.viewsapp;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // ШАГ 3. Интерфейс вынесен в XML-файл res/layout/second_layout.xml,
        // а в коде только подключаем его и работаем с элементами по id
        setContentView(R.layout.second_layout);

        // Получаем TextView по id, который указан в разметке: android:id="@+id/header"
        TextView header = findViewById(R.id.header);

        // Меняем текст уже из кода Java
        header.setText("Welcome to Android! (текст изменён из кода)");
    }
}
