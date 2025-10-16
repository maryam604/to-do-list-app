package com.example.to_dolist;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {
    EditText etregisteruser, etregisteremail, etregisterpassword, etregisterconfirmpassword;
    Button btnRegister;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);
        etregisteruser=findViewById(R.id.etregisteruser);
        etregisteremail = findViewById(R.id.etregisteremail);
        etregisterpassword = findViewById(R.id.etregisterpassword);
        etregisterconfirmpassword = findViewById(R.id.etregisterconfirmpassword);
        btnRegister = findViewById(R.id.btnRegister);
        btnRegister.setOnClickListener(v -> validateInputs());

    }
    private void validateInputs() {
        String username = etregisteruser.getText().toString().trim();
        String email = etregisteremail.getText().toString().trim();
        String password = etregisterpassword.getText().toString().trim();
        String confirmPassword = etregisterconfirmpassword.getText().toString().trim();

        if (TextUtils.isEmpty(username)) {
            etregisteruser.setError("Username required");
            etregisteruser.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(email)) {
            etregisteremail.setError("Email required");
            etregisteremail.requestFocus();
            return;
        }

        if (!email.contains("@") || !email.contains(".")) {
            etregisteremail.setError("Enter valid email");
            etregisteremail.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(password)) {
            etregisterpassword.setError("password?");
            etregisterpassword.requestFocus();
            return;
        }

        if (password.length() < 6) {
            etregisterpassword.setError("6 letters dalo");
            etregisterpassword.requestFocus();
            return;
        }

        if (!password.equals(confirmPassword)) {
            etregisterconfirmpassword.setError("nazar nhi aa raha match nhi ho raha 🧑‍🦯");
            etregisterconfirmpassword.requestFocus();
            return;
        }
        Toast.makeText(this, "mubarak ho 😒", Toast.LENGTH_SHORT).show();
    }

}
