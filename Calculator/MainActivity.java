package com.example.arithmetic_op;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    EditText e1, e2;
    Button add, sub, mul, div;
    TextView t1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        e1 = findViewById(R.id.one);
        e2 = findViewById(R.id.two);
        add = findViewById(R.id.add);
        sub = findViewById(R.id.sub);
        mul = findViewById(R.id.mul);
        div = findViewById(R.id.div);
        t1 = findViewById(R.id.display);

        add.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                    int n1 = Integer.parseInt(e1.getText().toString());
                    int n2 = Integer.parseInt(e2.getText().toString());
                    int sum = n1 + n2;
                    t1.setText("Addition: " + sum);

            }
        });

        sub.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                    int n1 = Integer.parseInt(e1.getText().toString());
                    int n2 = Integer.parseInt(e2.getText().toString());
                    int diff = n1 - n2;
                    t1.setText("Subtraction: " + diff);

            }
        });

        mul.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                    int n1 = Integer.parseInt(e1.getText().toString());
                    int n2 = Integer.parseInt(e2.getText().toString());
                    int product = n1 * n2;
                    t1.setText("Multiplication: " + product);
                }

        });

        div.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                    int n1 = Integer.parseInt(e1.getText().toString());
                    int n2 = Integer.parseInt(e2.getText().toString());

                    if (n2 == 0) {
                        Toast.makeText(MainActivity.this, "Cannot divide by zero", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    int divResult = n1 / n2;
                    t1.setText("Division: " + divResult);
                }

        });
    }


}