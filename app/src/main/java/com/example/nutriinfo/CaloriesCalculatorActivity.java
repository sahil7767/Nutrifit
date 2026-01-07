package com.example.nutriinfo;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.data.PieData;
import com.github.mikephil.charting.data.PieDataSet;
import com.github.mikephil.charting.data.PieEntry;
import com.github.mikephil.charting.utils.ColorTemplate;

import java.util.ArrayList;
import java.util.Collections;


public class CaloriesCalculatorActivity extends AppCompatActivity {
    private EditText weightInput, heightInput, ageInput;
    private Spinner genderSpinner, activityLevelSpinner;
    private Button calculateButton;
    private TextView resultText;
    private  PieChart pieChart;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_calories_cal);
        weightInput = findViewById(R.id.weightInput);
        heightInput = findViewById(R.id.heightInput);
        ageInput = findViewById(R.id.ageInput);
        genderSpinner = findViewById(R.id.genderSpinner);
        activityLevelSpinner = findViewById(R.id.activityLevelSpinner);
        calculateButton = findViewById(R.id.calculateButton);
        resultText = findViewById(R.id.resultText);
        pieChart = findViewById(R.id.pieChart);
        Toolbar toolbar = findViewById(R.id.toolbar2);
        setSupportActionBar(toolbar);
        getSupportActionBar().setTitle(" Calories Calculate ");
        calculateButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateCalories();

            }
        
        });

       
    }

private void displayPieChart(float totalCalories) {
    // Calculate the macro distribution in actual calories
    float proteinCalories = totalCalories * 0.35f; // 35% of total calories
    float carbsCalories = totalCalories * 0.35f; // 35% of total calories
    float fatsCalories = totalCalories * 0.30f; // 30% of total calories

    // Create entries with the actual calorie values
    ArrayList<PieEntry> entries = new ArrayList<>();
    entries.add(new PieEntry(proteinCalories, "Protein"));
    entries.add(new PieEntry(carbsCalories, "Carbs"));
    entries.add(new PieEntry(fatsCalories, "Fats"));

    // Create a PieDataSet and customize it
    PieDataSet dataSet = new PieDataSet(entries, "\n\tMacronutrient Breakdown");
    dataSet.setColors(ColorTemplate.COLORFUL_COLORS); // Use preset color templates
    dataSet.setValueTextSize(14f);
    dataSet.setValueTextColor(Color.WHITE);

    // Create PieData object and set it to the PieChart
    PieData data = new PieData(dataSet);
    pieChart.setData(data);

    // Customize the PieChart appearance
    pieChart.setUsePercentValues(false); // Do not use percentages, use actual values
    pieChart.setCenterText("Macros");
    pieChart.setCenterTextSize(18f);
    pieChart.setEntryLabelColor(Color.BLACK);
    pieChart.setEntryLabelTextSize(12f);
    pieChart.getDescription().setEnabled(false);

    // Refresh the chart
    pieChart.invalidate();
}




    private void calculateCalories() {
        String weightStr = weightInput.getText().toString();
        String heightStr = heightInput.getText().toString();
        String ageStr = ageInput.getText().toString();

        if(weightStr.isEmpty() || heightStr.isEmpty() || ageStr.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        double weight = Double.parseDouble(weightStr);
        double height = Double.parseDouble(heightStr);
        int age = Integer.parseInt(ageStr);
        String gender = genderSpinner.getSelectedItem().toString();
        String activityLevel = activityLevelSpinner.getSelectedItem().toString();

        // Calculate BMR based on gender
        double bmr;
        if (gender.equals("Male")) {
            bmr = 88.362 + (13.397 * weight) + (4.799 * height) - (5.677 * age);
        } else {
            bmr = 447.593 + (9.247 * weight) + (3.098 * height) - (4.330 * age);
        }


        double activityMultiplier;
        switch (activityLevel) {
            case "Sedentary (little or no exercise)":
                activityMultiplier = 1.2;
                break;
            case "Lightly active (light exercise/sports 1-3 days/week)":
                activityMultiplier = 1.375;
                break;
            case "Moderately active (moderate exercise/sports 3-5 days/week)":
                activityMultiplier = 1.55;
                break;
            case "Very active (hard exercise/sports 6-7 days a week)":
                  activityMultiplier = 1.725;
                break;
            default:
                activityMultiplier = 1.2;
        }

        double totalCalories = bmr * activityMultiplier;
        resultText.setText("Your daily calorie needs: " + String.format("%.0f", totalCalories) + " kcal");
        displayPieChart((float) totalCalories);
    }
}
