package com.example.to_dolist;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etusername, etpassword;
    Button btnlogin;
    TextView tvRegister;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etusername = findViewById(R.id.etusername);
        etpassword = findViewById(R.id.etpassword);
        btnlogin = findViewById(R.id.btnlogin);
        tvRegister = findViewById(R.id.tvRegister);

      // register page
        tvRegister.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, RegisterActivity.class);
            startActivity(intent);
        });


        btnlogin.setOnClickListener(v -> validateInputs());
    }


    private void validateInputs() {
        String username = etusername.getText().toString().trim();
        String password = etpassword.getText().toString().trim();

        if (TextUtils.isEmpty(username)) {
            etusername.setError("Username is required");
            etusername.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(password)) {
            etpassword.setError("Password nahi dena kya?");
            etpassword.requestFocus();
            return;
        }

        if (password.length() < 6) {
            etpassword.setError("Password must be at least 6 characters");
            etpassword.requestFocus();
            return;
        }

        Toast.makeText(this, "You logged in (for now 😄)", Toast.LENGTH_SHORT).show();
    }
}
