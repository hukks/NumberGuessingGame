package com.example.numberguessinggame;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.snackbar.Snackbar;

public class SplashActivity extends AppCompatActivity {
    private Button start;
    private RadioButton r1, r2, r3;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_splash);

        start = findViewById(R.id.button);
        r1 = findViewById(R.id.radioButton);
        r2 = findViewById(R.id.radioButton2);
        r3 = findViewById(R.id.radioButton3);


        start.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(SplashActivity.this, GameActivity2.class);

                if (!r1.isChecked() && !r2.isChecked() && !r3.isChecked()) {


                    Snackbar.make(v, "Please select the no. of digits", Snackbar.LENGTH_LONG);
                } else {

                    if (r1.isChecked()) {
                        intent.putExtra("one", true);
                    }
                    if (r2.isChecked()) {
                        intent.putExtra("two", true);
                    }
                    if (r3.isChecked()) {
                        intent.putExtra("three", true);
                    }
                    startActivity(intent);
                }
            }

        });
    }
}