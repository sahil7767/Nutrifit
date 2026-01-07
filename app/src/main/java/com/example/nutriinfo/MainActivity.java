package com.example.nutriinfo;


import android.content.Intent;
import android.os.Bundle; 
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
     Button SearchFood,CaloriesCal , FitnessMemes;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
         SearchFood= findViewById(R.id.searchfood);
        CaloriesCal = findViewById(R.id.Calorie_cal);
        FitnessMemes = findViewById(R.id.memes);


    SearchFood.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MainActivity.this, SearchRecipe.class);
                startActivity(intent);
            }
        });
        CaloriesCal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MainActivity.this, CaloriesCalculatorActivity.class);
                startActivity(intent);

            }
        });
        FitnessMemes.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Toast.makeText(MainActivity.this, "This Feature is Comming Soon", Toast.LENGTH_SHORT).show();
            }
        });

    }
}