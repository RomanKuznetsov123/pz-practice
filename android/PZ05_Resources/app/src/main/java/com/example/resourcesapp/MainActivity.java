package com.example.resourcesapp;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Calendar;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TextView textFromCode = findViewById(R.id.textFromCode);

        // Строки берём из ресурсов headers.xml через getString()
        String header = getString(R.string.header_title);
        String subtitle = getString(R.string.header_subtitle);

        textFromCode.setText(header + "\n" + subtitle + "\n" + getString(R.string.header_hello));

        // Строка с форматированием: %1$s - строка, %2$d и %3$d - целые числа
        Calendar calendar = Calendar.getInstance();
        String userName = "Студент";
        int hour = calendar.get(Calendar.HOUR_OF_DAY);
        int minute = calendar.get(Calendar.MINUTE);

        String welcome = getString(R.string.welcome_message, userName, hour, minute);

        TextView textFormatted = findViewById(R.id.textFormatted);
        textFormatted.setText(welcome);

        // Plurals: система сама выбирает правильную форму слова для числа
        TextView textPlurals = findViewById(R.id.textPlurals);
        textPlurals.setText(
                getResources().getQuantityString(R.plurals.flowers, 1, 1) + "\n" +
                getResources().getQuantityString(R.plurals.flowers, 3, 3) + "\n" +
                getResources().getQuantityString(R.plurals.flowers, 5, 5) + "\n" +
                getResources().getQuantityString(R.plurals.flowers, 21, 21));

        // Массив строк из ресурса languages.xml
        String[] languages = getResources().getStringArray(R.array.languages);
        StringBuilder languagesText = new StringBuilder("Языки программирования:");
        for (String language : languages) {
            languagesText.append("\n• ").append(language);
        }

        TextView textArray = findViewById(R.id.textArray);
        textArray.setText(languagesText.toString());

        // Dimens: getDimension() возвращает уже пиксели, поэтому setTextSize
        // вызываем с единицей TypedValue.COMPLEX_UNIT_PX
        float textSize = getResources().getDimension(R.dimen.text_size);
        TextView textDimens = findViewById(R.id.textDimens);
        textDimens.setTextSize(android.util.TypedValue.COMPLEX_UNIT_PX, textSize);

        // Цвета из ресурсов в коде Java
        int textColor = getResources().getColor(R.color.my_text_color, null);
        int backgroundColor = getResources().getColor(R.color.my_background_color, null);

        TextView textColorsCode = findViewById(R.id.textColorsCode);
        textColorsCode.setTextColor(textColor);
        textColorsCode.setBackgroundColor(backgroundColor);
    }
}
