package com.example.controlsapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private TextView resultField;
    private TextView operationField;
    private EditText numberField;

    // Первое число (левый операнд) и последняя выбранная операция
    private Double operand = null;
    private String lastOperation = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        resultField = findViewById(R.id.resultField);
        operationField = findViewById(R.id.operationField);
        numberField = findViewById(R.id.numberField);
    }

    // Нажатие на цифровую кнопку: просто дописываем цифру в поле ввода
    public void onNumberClick(View view) {
        Button button = (Button) view;
        String number = button.getText().toString();

        // Запятая в поле ввода заменяется на точку,
        // чтобы Double.parseDouble() смог разобрать число
        if (number.equals(",")) {
            number = ".";
        }

        numberField.append(number);
    }

    // Нажатие на кнопку операции ( + - * / = )
    public void onOperationClick(View view) {
        String operation = ((Button) view).getText().toString();

        // Если нажали "=" - сразу считаем результат
        if (operation.equals("=")) {
            performOperation();
            operationField.setText("");
            return;
        }

        // Иначе запоминаем первое число и операцию
        if (numberField.getText().length() > 0) {
            operand = getNumberFromField();
            lastOperation = operation;
            operationField.setText(operand + " " + lastOperation);
            numberField.setText("");
        }
    }

    // Вычисление результата
    public void performOperation() {
        if (lastOperation == null) {
            return;
        }

        double secondOperand;
        try {
            secondOperand = getNumberFromField();
        } catch (NumberFormatException e) {
            resultField.setText("Ошибка ввода");
            return;
        }

        double result = 0;
        switch (lastOperation) {
            case "+":
                result = operand + secondOperand;
                break;
            case "-":
                result = operand - secondOperand;
                break;
            case "*":
                result = operand * secondOperand;
                break;
            case "/":
                if (secondOperand == 0) {
                    resultField.setText("Деление на ноль");
                    return;
                }
                result = operand / secondOperand;
                break;
        }

        resultField.setText(String.valueOf(result));

        // Результат становится первым числом для следующей операции
        operand = result;
        numberField.setText("");
    }

    // Читаем число из поля ввода, запятую меняем на точку
    private double getNumberFromField() {
        String text = numberField.getText().toString().replace(',', '.');
        return Double.parseDouble(text);
    }

    // Сохраняем состояние при повороте экрана / сворачивании
    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);

        if (operand != null) {
            outState.putDouble("operand", operand);
        }
        if (lastOperation != null) {
            outState.putString("lastOperation", lastOperation);
        }
        outState.putString("result", resultField.getText().toString());
        outState.putString("operation", operationField.getText().toString());
        outState.putString("number", numberField.getText().toString());
    }

    // Восстанавливаем состояние
    @Override
    protected void onRestoreInstanceState(Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);

        if (savedInstanceState.containsKey("operand")) {
            operand = savedInstanceState.getDouble("operand");
        }
        lastOperation = savedInstanceState.getString("lastOperation");
        resultField.setText(savedInstanceState.getString("result", ""));
        operationField.setText(savedInstanceState.getString("operation", ""));
        numberField.setText(savedInstanceState.getString("number", ""));
    }
}
