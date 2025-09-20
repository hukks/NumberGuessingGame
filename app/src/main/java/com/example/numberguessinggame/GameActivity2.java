package com.example.numberguessinggame;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class GameActivity2 extends AppCompatActivity {

    private TextView hint, right , left;
    private Button confirm;
    private EditText guess;
    boolean twodigit,threedigit,fourdigit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_game2);



        hint = findViewById(R.id.hint);
        right = findViewById(R.id.textView2);

        left = findViewById(R.id.textView3);confirm = findViewById(R.id.button2);
        guess = findViewById(R.id.editTextNumber);

        twodigit= getIntent().getBooleanExtra("two", false);
        threedigit= getIntent().getBooleanExtra("three", false);
        fourdigit= getIntent().getBooleanExtra("four", false);


        if(twodigit){
            Random= r.nextInt( 90)+10;
        }
        if(threedigit){
            Random= r.nextInt( 900)+100;
        }

        if(fourdigit){
            Random= r.nextInt( 9000)+100;
        }
        confirm.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String guess = edittextguess.getText().toString();
                if(guess.equals(""))
                {
                    Toast.makeText(GameActivity2.this, "pls eneter a text",Toast.LENGTH_LONG).show();
                }
                else {
                    left.setVisibility(View.VISIBLE);
                    right.setVisibility(View.VISIBLE);
                    hint.setVisibility(View.VISIBLE);
                    remainingright--;

                    int userguess= Integer.parseInt(guess);

                    left.setText(guess);
                    right.setText(remainingright);

                    if(random == userguess) {
                        hint.setText("yourr guess is rightt!!");

                        AlertDialog.Builder builder = new AlertDialog.Builder(GameActivity2.this);
                    builder.setTitle("number guessing game");
                    builder.setCancelable(false);
                    builder.setMessage("Congratulations. your guess is correct." +
                            "Would you like to play again?");
                    builder.setPositiveButton("YES", new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            Intent intent = new Intent(GameActivity2.this,SplashActivity.class);
                            startActivity(intent);
                            finish();
                        }
                    });


                    if (random> userguess){
                        hint.setText("increase your guess");
                    }
                    if (random < userguess){

                        hint.setText("lower your guess");
                    }

                    if ( remainingright==0){

                        edittextguess.setText("");
                    }
                }
            }
        });



        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}