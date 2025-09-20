package com.example.numberguessinggame;

import static kotlin.random.RandomKt.nextInt;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.Random;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;




public class GameActivity2 extends AppCompatActivity {

    private TextView hint, right, left;
    private Button confirm;
    private EditText edittextguess;

    boolean twodigit, threedigit, fourdigit;
    Random r = new Random();
    int random;
    int remainingright = 10;
    ArrayList<Integer> guesslist = new ArrayList<>();
    int userattempt = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_game2);


        hint = findViewById(R.id.hint);
        right = findViewById(R.id.textView2);

        left = findViewById(R.id.textView3);
        confirm = findViewById(R.id.button2);
        edittextguess = findViewById(R.id.editTextNumber);

        twodigit = getIntent().getBooleanExtra("two", false);
        threedigit = getIntent().getBooleanExtra("three", false);
        fourdigit = getIntent().getBooleanExtra("four", false);


        if (twodigit) {
            random = r.nextInt(90) + 10;
        }
        if (threedigit) {
            random = r.nextInt(900) + 100;
        }

        if (fourdigit) {
            random = r.nextInt(9000) + 100;
        }
        confirm.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String guess = edittextguess.getText().toString();
                if (guess.equals("")) {
                    Toast.makeText(GameActivity2.this, "pls eneter a text", Toast.LENGTH_LONG).show();
                } else {
                    left.setVisibility(View.VISIBLE);
                    right.setVisibility(View.VISIBLE);
                    hint.setVisibility(View.VISIBLE);
                    userattempt++;
                    remainingright--;

                    int userguess = Integer.parseInt(guess);
                    guesslist.add(userguess);

                    left.setText("your last guess is :" + guess);
                    right.setText("your remaining right :" + remainingright);

                    if (random == userguess) {
                        hint.setText("yourr guess is rightt!!");

                        AlertDialog.Builder builder = new AlertDialog.Builder(GameActivity2.this);
                        builder.setTitle("number guessing game");
                        builder.setCancelable(false);
                        builder.setMessage("Congratulations. your guess is correct." +
                                "Would you like to play again?");
                        builder.setPositiveButton("YES", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                Intent intent = new Intent(GameActivity2.this, SplashActivity.class);
                                startActivity(intent);
                                finish();
                            }
                        });

                        builder.setNegativeButton("NO", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                moveTaskToBack(true);
                                android.os.Process.killProcess(android.os.Process.myPid());
                                System.exit(1);
                            }
                        });
                        builder.create().show();


                        if (random > userguess) {
                            hint.setText("increase your guess");
                        }
                        if (random < userguess) {

                            hint.setText("lower your guess");
                        }

                        if (remainingright == 0) {
                            builder = new AlertDialog.Builder(GameActivity2.this);
                            builder.setTitle("number guessing game");
                            builder.setCancelable(false);
                            builder.setMessage("Sorry your right to guess is over" +
                                    "Would you like to play again?");
                            builder.setPositiveButton("YES", new DialogInterface.OnClickListener() {
                                @Override
                                public void onClick(DialogInterface dialog, int which) {
                                    Intent intent = new Intent(GameActivity2.this, SplashActivity.class);
                                    startActivity(intent);
                                    finish();
                                }
                            });

                            builder.setNegativeButton("NO", new DialogInterface.OnClickListener() {
                                @Override
                                public void onClick(DialogInterface dialog, int which) {
                                    moveTaskToBack(true);
                                    android.os.Process.killProcess(android.os.Process.myPid());
                                    System.exit(1);
                                }
                            });
                            builder.create().show();

                        }
                    }
                    edittextguess.setText("");

                }
            }
        });
    }
}




