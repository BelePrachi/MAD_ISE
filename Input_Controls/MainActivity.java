package com.example.input_controls1;

import android.annotation.SuppressLint;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RatingBar;
import android.widget.Spinner;
import android.widget.Toast;
import android.widget.ToggleButton;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    ConstraintLayout mainLayout;

    Spinner spinner;
    String[] subjects = {"ML","SDB", "CD", "MAD"};
    RadioGroup radioGroup;
    RatingBar ratingBar;
    ProgressBar progressBar;
    Button btn;
    ToggleButton toggle;




    @SuppressLint({"MissingInflatedId", "ResourceAsColor"})
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        mainLayout=findViewById(R.id.main);
        spinner = findViewById(R.id.spinner);
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1, subjects);
        spinner.setAdapter(adapter);


        radioGroup = findViewById(R.id.radioGroup);
        ratingBar = findViewById(R.id.ratingBar);
        progressBar = findViewById(R.id.progressBar);
        btn = findViewById(R.id.button);
        toggle = findViewById(R.id.toggleButton1);
        toggle.setOnCheckedChangeListener((buttonView, isChecked) -> {

            if (isChecked) {
                mainLayout.setBackgroundColor(Color.BLACK);
            } else {

                mainLayout.setBackgroundColor(Color.WHITE);
            }
        });


        btn.setOnClickListener(v -> {

            progressBar.setVisibility(View.VISIBLE);

            String sub = spinner.getSelectedItem().toString();
            int id = radioGroup.getCheckedRadioButtonId();
            RadioButton rb = findViewById(id);

            String feedback = (rb != null) ? rb.getText().toString() : "None";
            float rating = ratingBar.getRating();

            progressBar.postDelayed(() -> {
                progressBar.setVisibility(View.GONE);

                Toast.makeText(MainActivity.this, "Submitted ", Toast.LENGTH_LONG).show();

            }, 2000);
        });




        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}