package com.example.myapp20;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText editA = findViewById(R.id.editA);
        EditText editB = findViewById(R.id.editB);
        EditText editC = findViewById(R.id.editC);
        Button buttonSolve = findViewById(R.id.buttonSolve);
        final TextView textResult = findViewById(R.id.textResult);

        buttonSolve.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String aStr = editA.getText().toString().trim();
                String bStr = editB.getText().toString().trim();
                String cStr = editC.getText().toString().trim();

                if (aStr.isEmpty() || bStr.isEmpty() || cStr.isEmpty()) {
                    textResult.setText("Заповніть усі поля!");
                    return;
                }

                try {
                    double a = Double.parseDouble(aStr);
                    double b = Double.parseDouble(bStr);
                    double c = Double.parseDouble(cStr);

                    if (Math.abs(a) < 0.000001) {
                        textResult.setText("Помилка: a не може бути 0");
                        return;
                    }

                    double d = b * b - 4 * a * c;
                    String result;

                    if (d > 0) {
                        double x1 = (-b + Math.sqrt(d)) / (2 * a);
                        double x2 = (-b - Math.sqrt(d)) / (2 * a);
                        result = String.format("Два корені:\nx1 = %.4f\nx2 = %.4f", x1, x2);
                    } else if (Math.abs(d) <= 0.000001) {
                        double x = -b / (2 * a);
                        result = String.format("Один корінь:\nx = %.4f", x);
                    } else {
                        result = "Немає дійсних коренів";
                    }

                    textResult.setText(result);
                } catch (NumberFormatException e) {
                    textResult.setText("Введіть коректні числа!");
                }
            }
        });
    }
}