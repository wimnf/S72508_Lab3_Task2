package com.example.s72508_lab3_task2;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {
    private EditText edtName;
    private Button btnHello;
    private TextView txtResult;

    // New components for Task 2.5
    private Button btnCount;
    private TextView txtCount;
    private int clickCount = 0; // State variable for the click count

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Link UI objects
        edtName = findViewById(R.id.edtName);
        btnHello = findViewById(R.id.btnHello);
        txtResult = findViewById(R.id.txtResult);

        // Link new UI objects
        btnCount = findViewById(R.id.btnCount);
        txtCount = findViewById(R.id.txtCount);

        // 1. Attach Java Event Listener for "Say Hello" button
        btnHello.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = edtName.getText().toString().trim();
                if (name.isEmpty()) {
                    Toast.makeText(MainActivity.this,
                            "Please enter your name",
                            Toast.LENGTH_SHORT).show();
                } else {
                    txtResult.setText("Hello, " + name + "!");
                }
            }
        });

        // 2. Attach Java Event Listener for "Count Clicks" button
        btnCount.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // i. Increase clickCount by 1
                clickCount++;

                // ii. Update the TextView
                txtCount.setText("Clicks: " + clickCount);

                // iii. Show a Toast message when the count reaches 5
                if (clickCount == 5) {
                    Toast.makeText(MainActivity.this,
                            "You clicked 5 times!",
                            Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}