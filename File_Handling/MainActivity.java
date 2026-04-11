package com.example.file_handling;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Environment;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;

public class MainActivity extends AppCompatActivity {
    Button b1, b2;
    EditText e1, e2;
    TextView t1;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        EdgeToEdge.enable(this);


        b1 = findViewById(R.id.button);
        b2 = findViewById(R.id.button2);
        e1 = findViewById(R.id.editTextText);
        e2 = findViewById(R.id.editTextText2);
        t1 = findViewById(R.id.textView2);


        b1.setOnClickListener(view -> {
            String uname = e1.getText().toString();
            String pass = e2.getText().toString();
//            String file = "abc.txt";

            try {
                File file = new File(Environment.getExternalStoragePublicDirectory(
                        Environment.DIRECTORY_DOWNLOADS), "abc.txt");

                FileOutputStream fout = new FileOutputStream(file);
//                FileOutputStream fout = openFileOutput(file, MODE_APPEND);
                fout.write((uname + " " + pass + "\n").getBytes());
                fout.close();

                Toast.makeText(this, " Data Saved ", Toast.LENGTH_SHORT).show();
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
        b2.setOnClickListener(view -> {
            String file = "abc.txt";
            try {
                FileInputStream fin = openFileInput(file);
                int i;
                StringBuilder str = new StringBuilder();

                while ((i = fin.read()) != -1) {
                    str.append((char) i);
                }

                t1.setText(str.toString());
                fin.close();

            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}