package com.example.userregistrationpage;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        EditText etName = findViewById(R.id.username);
        EditText etEmail = findViewById(R.id.Email);
        EditText etAge = findViewById(R.id.age);
        EditText etAddress = findViewById(R.id.Address);
        RadioGroup rgGender = findViewById(R.id.rgGender);
        Button btnRegister = findViewById(R.id.signupbtn);
        TextView tvSuccess = findViewById(R.id.tvSuccess);

        btnRegister.setOnClickListener(view -> {

            String name = etName.getText().toString();
            String email = etEmail.getText().toString();
            String age = etAge.getText().toString();
            String address = etAddress.getText().toString();

            int selectedId = rgGender.getCheckedRadioButtonId();
            String gender;
            if (selectedId != -1) {
                RadioButton selectedRadioButton = findViewById(selectedId);
                gender = selectedRadioButton.getText().toString();
            } else {
                gender = "Not Selected";
            }

            if (!name.isEmpty() && !email.isEmpty() && !age.isEmpty() && !address.isEmpty() && selectedId != -1) {

                String successMessage = "Registration Successful!\n\n"
                        + "Name: " + name + "\n"
                        + "Age: " + age + "\n"
                        + "Email: " + email + "\n"
                        + "Address: " + address + "\n"
                        + "Gender: " + gender + "\n"
                        + "\n\nThank you for registering!";

                tvSuccess.setText(successMessage);
                tvSuccess.setVisibility(View.VISIBLE);

            } else {
                Toast.makeText(MainActivity.this, "Please fill in all fields.", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
