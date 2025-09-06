package com.example.kalkulator;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity implements View.OnClickListener{

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        Button buttonSimpleCalc = findViewById(R.id.button_simple_calc);
        Button buttonAdvancedCalc = findViewById(R.id.button_advanced_calc);
        Button buttonAbout = findViewById(R.id.button_about);
        Button buttonExit = findViewById(R.id.button_exit);

        buttonSimpleCalc.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, SimpleCalculatorActivity.class);
            startActivity(intent);
        });
        buttonAdvancedCalc.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AdvancedCalculatorActivity.class);
            startActivity(intent);
        });

        buttonAbout.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, About.class);
            startActivity(intent);
        });

        buttonExit.setOnClickListener(v -> finish());
    }
    @Override
    public void onClick(View view)
    {

    }
}