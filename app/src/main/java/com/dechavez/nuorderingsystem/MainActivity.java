
package com.dechavez.nuorderingsystem;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.Toast;
import android.content.SharedPreferences;
import android.text.method.PasswordTransformationMethod;
import android.text.method.HideReturnsTransformationMethod;

public class MainActivity extends Activity {

    private SharedPreferences preferences;

    // Temporary registration information
    private String fullName;
    private String address;
    private String email;
    private String username;
    private String contactNumber;
    private String password;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        preferences = getSharedPreferences("NUUserAccount", MODE_PRIVATE);

        showLoginScreen();
    }

    // =========================
    // PASSWORD VISIBILITY
    // =========================

    private void setupPasswordToggle(EditText passwordField, CheckBox showPassword) {

        showPassword.setOnCheckedChangeListener((buttonView, isChecked) -> {

            int cursorPosition = passwordField.getSelectionStart();

            if (isChecked) {
                passwordField.setTransformationMethod(
                        HideReturnsTransformationMethod.getInstance());
            } else {
                passwordField.setTransformationMethod(
                        PasswordTransformationMethod.getInstance());
            }

            if (cursorPosition >= 0) {
                passwordField.setSelection(
                        Math.min(cursorPosition, passwordField.length()));
            }
        });
    }

    // =========================
    // LOGIN SCREEN
    // =========================

    private void showLoginScreen() {

        setContentView(R.layout.activity_main);

        EditText usernameInput = findViewById(R.id.usernameInput);
        EditText passwordInput = findViewById(R.id.passwordInput);

        CheckBox showLoginPassword = findViewById(R.id.showLoginPassword);

        Button loginButton = findViewById(R.id.loginButton);
        Button registerLink = findViewById(R.id.registerLink);

        setupPasswordToggle(passwordInput, showLoginPassword);

        loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String enteredUsername =
                        usernameInput.getText().toString().trim();

                String enteredPassword =
                        passwordInput.getText().toString();

                String savedUsername =
                        preferences.getString("username", "");

                String savedPassword =
                        preferences.getString("password", "");

                if (enteredUsername.isEmpty() || enteredPassword.isEmpty()) {

                    Toast.makeText(MainActivity.this,
                            "Please enter your username and password.",
                            Toast.LENGTH_SHORT).show();

                } else if (savedUsername.isEmpty()) {

                    Toast.makeText(MainActivity.this,
                            "No registered account found. Please register first.",
                            Toast.LENGTH_SHORT).show();

                } else if (enteredUsername.equals(savedUsername)
                        && enteredPassword.equals(savedPassword)) {

                    Toast.makeText(MainActivity.this,
                            "Login successful!",
                            Toast.LENGTH_SHORT).show();

                    showHomeScreen();

                } else {

                    Toast.makeText(MainActivity.this,
                            "Incorrect username or password.",
                            Toast.LENGTH_SHORT).show();
                }
            }
        });

        registerLink.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                showRegistrationScreen();
            }
        });
    }

    // =========================
    // REGISTRATION SCREEN
    // =========================

    private void showRegistrationScreen() {

        setContentView(R.layout.activity_register);

        EditText nameInput = findViewById(R.id.nameInput);
        EditText addressInput = findViewById(R.id.addressInput);
        EditText emailInput = findViewById(R.id.emailInput);
        EditText usernameRegisterInput =
                findViewById(R.id.usernameRegisterInput);
        EditText contactInput = findViewById(R.id.contactInput);

        EditText registerPasswordInput =
                findViewById(R.id.registerPasswordInput);

        EditText confirmPasswordInput =
                findViewById(R.id.confirmPasswordInput);

        CheckBox showRegisterPassword =
                findViewById(R.id.showRegisterPassword);

        CheckBox showConfirmPassword =
                findViewById(R.id.showConfirmPassword);

        Button registerButton = findViewById(R.id.registerButton);

        setupPasswordToggle(registerPasswordInput, showRegisterPassword);
        setupPasswordToggle(confirmPasswordInput, showConfirmPassword);

        registerButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String enteredName =
                        nameInput.getText().toString().trim();

                String enteredAddress =
                        addressInput.getText().toString().trim();

                String enteredEmail =
                        emailInput.getText().toString().trim();

                String enteredUsername =
                        usernameRegisterInput.getText().toString().trim();

                String enteredContact =
                        contactInput.getText().toString().trim();

                String enteredPassword =
                        registerPasswordInput.getText().toString();

                String confirmPassword =
                        confirmPasswordInput.getText().toString();

                if (enteredName.isEmpty()
                        || enteredAddress.isEmpty()
                        || enteredEmail.isEmpty()
                        || enteredUsername.isEmpty()
                        || enteredContact.isEmpty()
                        || enteredPassword.isEmpty()
                        || confirmPassword.isEmpty()) {

                    Toast.makeText(MainActivity.this,
                            "Please complete all fields.",
                            Toast.LENGTH_SHORT).show();

                    return;
                }

                if (!enteredPassword.equals(confirmPassword)) {

                    Toast.makeText(MainActivity.this,
                            "Passwords do not match.",
                            Toast.LENGTH_SHORT).show();

                    return;
                }

                if (enteredPassword.length() < 6) {

                    Toast.makeText(MainActivity.this,
                            "Password must be at least 6 characters.",
                            Toast.LENGTH_SHORT).show();

                    return;
                }

                // Store registration data temporarily
                fullName = enteredName;
                address = enteredAddress;
                email = enteredEmail;
                username = enteredUsername;
                contactNumber = enteredContact;
                password = enteredPassword;

                // Proceed to profile review
                showProfileScreen();
            }
        });
    }

    // =========================
    // PROFILE SCREEN
    // =========================

    private void showProfileScreen() {

        setContentView(R.layout.activity_profile);

        TextView profileName = findViewById(R.id.profileName);
        TextView profileAddress = findViewById(R.id.profileAddress);
        TextView profileEmail = findViewById(R.id.profileEmail);
        TextView profileContact = findViewById(R.id.profileContact);

        Button confirmButton = findViewById(R.id.confirmButton);

        profileName.setText(fullName);
        profileAddress.setText(address);
        profileEmail.setText(email);
        profileContact.setText(contactNumber);

        confirmButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                showConfirmationScreen();
            }
        });
    }

    // =========================
    // CONFIRMATION SCREEN
    // =========================

    private void showConfirmationScreen() {

        setContentView(R.layout.activity_confirmation);

        TextView confirmationName =
                findViewById(R.id.confirmationName);

        Button homeButton = findViewById(R.id.homeButton);

        confirmationName.setText(fullName);

        homeButton.setText("PROCEED TO LOGIN");

        homeButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                // Save account only after confirmation
                SharedPreferences.Editor editor = preferences.edit();

                editor.putString("fullName", fullName);
                editor.putString("address", address);
                editor.putString("email", email);
                editor.putString("username", username);
                editor.putString("contact", contactNumber);
                editor.putString("password", password);

                editor.apply();

                Toast.makeText(MainActivity.this,
                        "Registration completed successfully!",
                        Toast.LENGTH_SHORT).show();

                showLoginScreen();
            }
        });
    }

    // =========================
    // HOME SCREEN
    // =========================

    private void showHomeScreen() {

        setContentView(R.layout.activity_home);

        TextView homeName = findViewById(R.id.homeName);
        TextView homeAddress = findViewById(R.id.homeAddress);
        TextView homeEmail = findViewById(R.id.homeEmail);
        TextView homeUsername = findViewById(R.id.homeUsername);
        TextView homeContact = findViewById(R.id.homeContact);

        Button logoutButton = findViewById(R.id.logoutButton);

        String savedName = preferences.getString("fullName", "");
        String savedAddress = preferences.getString("address", "");
        String savedEmail = preferences.getString("email", "");
        String savedUsername = preferences.getString("username", "");
        String savedContact = preferences.getString("contact", "");

        homeName.setText(savedName);
        homeAddress.setText(savedAddress);
        homeEmail.setText(savedEmail);
        homeUsername.setText(savedUsername);
        homeContact.setText(savedContact);

        logoutButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Toast.makeText(MainActivity.this,
                        "You have logged out.",
                        Toast.LENGTH_SHORT).show();

                showLoginScreen();
            }
        });
    }
}
