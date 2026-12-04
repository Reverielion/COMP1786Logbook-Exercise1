package com.example.coursework_logbook1;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Locale;

public class MainActivity extends AppCompatActivity {
    private RadioGroup rg;
    private RadioButton rb;
    private EditText weightTextView;
    private EditText heightTextView;
    private Button calculate;
    private TextView result;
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
        rg = findViewById(R.id.rgroup);
        rb = findViewById(R.id.metricRadio);
        weightTextView = findViewById(R.id.weightInput);
        heightTextView = findViewById(R.id.heightInput);
        calculate = findViewById(R.id.button);
        result = findViewById(R.id.resultView);

        rg.setOnCheckedChangeListener(((group, checkedId) -> updateHints()));
        calculate.setOnClickListener(v -> calculateBMI());
        updateHints();
    }

    //method for updating hints
    private void updateHints() {
        if (rb.isChecked()){
            weightTextView.setHint("Weight (kg: 1-300)");
            heightTextView.setHint("height (cm: 1-300)");
        } else {
            weightTextView.setHint("Weight (lb: 1-1000)");
            heightTextView.setHint("height (in: 1-120)");
        }
    }

    //method for calculating BMI
    private void calculateBMI() {
        String weightStr = weightTextView.getText().toString().trim();
        String heightStr = heightTextView.getText().toString().trim();
        double weight;
        double height;
        try {
            weight = Double.parseDouble(weightStr);
            height = Double.parseDouble(heightStr);
        } catch (NumberFormatException e) {
            errorMessage("Please enter valid numeric values for both weight and height.");
            return;
        }
        boolean isMetric = rb.isChecked();
        double bmi;
        if (isMetric) {
            if (weight < 1.0 || weight > 300.0) {
                errorMessage("Weight in kg must be between 1 and 300.");
                return;
            }
            if (height < 1.0 || height > 300.0) {
                errorMessage("Height in cm must be between 1 and 300.");
                return;
            }
            double heightMeters = height / 100.0;
            bmi = weight / (heightMeters * heightMeters);
        } else {
            if (weight < 2.0 || weight > 1100.0) {
                errorMessage("Weight in lb must be between 1 and 1000.");
                return;
            }
            if (height < 12.0 || height > 120.0) {
                errorMessage("Height in inches must be between 1 and 120.");
                return;
            }
            bmi = (weight / (height * height)) * 703.0;
        }

        String category;
        int textColor;
        int bgColor;

        if (bmi < 18.5) {
            category = "Underweight";
            textColor = 0xFF0D47A1;
            bgColor = 0xFFE3F2FD;
        } else if (bmi < 25.0) {
            category = "Healthy weight";
            textColor = 0xFF1B5E20;
            bgColor = 0xFFE8F5E9;
        } else if (bmi < 30.0) {
            category = "Overweight";
            textColor = 0xFFE65100;
            bgColor = 0xFFFFF3E0;
        } else {
            category = "Obesity";
            textColor = 0xFFB71C1C;
            bgColor = 0xFFFFEBEE;
        }
        result.setBackgroundColor(bgColor);
        result.setTextColor(textColor);
        result.setText(String.format(Locale.US, "BMI: %.1f — %s", bmi, category));
    }

    //method for setting error message
    private void errorMessage(String message){
        result.setBackgroundColor(0xFFFFFFFF);
        result.setTextColor(0xFF000000);
        result.setText(message);
    }
}