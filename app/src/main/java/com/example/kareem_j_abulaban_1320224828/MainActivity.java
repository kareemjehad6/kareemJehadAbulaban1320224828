package com.example.kareem_j_abulaban_1320224828;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Patterns;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.kareem_j_abulaban_1320224828.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding mainBinding ;
    private boolean doubleBackToExitPressedOnce = false;
    private static final int BACK_PRESS_DELAY = 5000;
    private final android.os.Handler backHandler = new android.os.Handler();
    private final Runnable resetBackRunnable = () -> doubleBackToExitPressedOnce = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        mainBinding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(mainBinding.getRoot());

        ViewCompat.setOnApplyWindowInsetsListener(mainBinding.getRoot(), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        mainBinding.btnLogin.setEnabled(false);


        final TextWatcher loginTextWatcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

                String email = mainBinding.edEmail.getText().toString().trim();
                String password = mainBinding.edPassword.getText().toString().trim();

                boolean isEmailValid = !email.isEmpty() && Patterns.EMAIL_ADDRESS.matcher(email).matches();

                if (isEmailValid) {
                    mainBinding.edEmail.setBackgroundTintList(ColorStateList.valueOf(Color.GREEN));
                } else if (!email.isEmpty()) {
//                    Toast.makeText(MainActivity.this, "Invalid email", Toast.LENGTH_SHORT).show();
                    mainBinding.edEmail.setBackgroundTintList(ColorStateList.valueOf(Color.RED));
                } else {
                    mainBinding.edEmail.setBackgroundTintList(null);
                }


                if (password.length() >= 6) {
                    mainBinding.edPassword.setBackgroundTintList(ColorStateList.valueOf(Color.GREEN));
                } else if (!password.isEmpty()) {
                    mainBinding.edPassword.setBackgroundTintList(ColorStateList.valueOf(Color.RED));
//                    Toast.makeText(MainActivity.this, "Password must be at least 6 characters", Toast.LENGTH_SHORT).show();

                } else {
                    mainBinding.edPassword.setBackgroundTintList(null);
                }
                mainBinding.btnLogin.setEnabled(isEmailValid && password.length() >= 6);
            }

            @Override
            public void afterTextChanged(Editable s) {}
        };

        mainBinding.edEmail.addTextChangedListener(loginTextWatcher);
        mainBinding.edPassword.addTextChangedListener(loginTextWatcher);
        mainBinding.btnExit.setOnClickListener(v -> {
            getOnBackPressedDispatcher().onBackPressed();
        });

        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                if (doubleBackToExitPressedOnce) {
                    backHandler.removeCallbacks(resetBackRunnable);
                    finish();
                    return;
                }

                doubleBackToExitPressedOnce = true;
                Toast.makeText(MainActivity.this, "Press the back button again to exit", Toast.LENGTH_SHORT).show();
                backHandler.postDelayed(resetBackRunnable, BACK_PRESS_DELAY);
            }
        });

        mainBinding.btnLogin.setOnClickListener(v -> {
            Intent intent = new Intent(this, ModeActivity.class);
            startActivity(intent);
        });


    }

    protected void onResume() {
        super.onResume();

        mainBinding.edEmail.setText("");
        mainBinding.edEmail.setHint("Email");
        mainBinding.edEmail.setBackgroundTintList(null);

        mainBinding.edPassword.setText("");
        mainBinding.edPassword.setHint("Password");
        mainBinding.edPassword.setBackgroundTintList(null);

        mainBinding.btnLogin.setEnabled(false);
    }


    @Override
    protected void onDestroy() {
        super.onDestroy();
        backHandler.removeCallbacks(resetBackRunnable);
    }
}