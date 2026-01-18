package com.prathamesh.smartsrcoes;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;

public class LoginStudent extends AppCompatActivity {
    private static final String PREF_USER_LOGGED_IN = "user_logged_in";
    private FirebaseAuth auth;
    private EditText emailET, passwordET;
    private Button loginBtn;
    private TextView supRedirect;
    FirebaseFirestore db = FirebaseFirestore.getInstance();

    @Override
    public void onStart() {
        super.onStart();

        SharedPreferences preferences = PreferenceManager.getDefaultSharedPreferences(this);
        boolean isUserLoggedIn = preferences.getBoolean(PREF_USER_LOGGED_IN, false);

        if (isUserLoggedIn) {
            navigateToHomepage();
        } else {
            FirebaseUser currentUser = auth.getCurrentUser();
            if (currentUser != null) {
                navigateToHomepage();
            } else {
                // If not logged in, stay on the login screen
                // Display login and signup options (already handled in onCreate)
            }
        }
    }

    private void navigateToHomepage() {
        Intent intent = new Intent(LoginStudent.this, MainActivity.class);
        startActivity(intent);
        finish();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login_student);

        auth = FirebaseAuth.getInstance();

        emailET = findViewById(R.id.log_email);
        passwordET = findViewById(R.id.log_pass);
        loginBtn = findViewById(R.id.log_button);
        supRedirect = findViewById(R.id.sup_Redirect);

        loginBtn.setOnClickListener(v -> {
            String email = emailET.getText().toString();
            String password = passwordET.getText().toString();

            if (TextUtils.isEmpty(email) || TextUtils.isEmpty(password)) {

                Toast.makeText(LoginStudent.this, "All fields required", Toast.LENGTH_SHORT).show();
                return;
            }
            checkUserRole(email, password);

        });

        supRedirect.setOnClickListener(v -> startActivity(new Intent(LoginStudent.this, SignUpStudent.class)));
    }
    private void checkUserRole(String email, String password) {
        db.collection("users")  // Change collection name if necessary
                .whereEqualTo("Email", email)
                .get()
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful() && !task.getResult().isEmpty()) {
                        DocumentSnapshot document = task.getResult().getDocuments().get(0);
                        String role = document.getString("Role");

                        if (role != null && role.equals("User")) {
                            loginUser(email, password);
                        } else {
                            Toast.makeText(LoginStudent.this, "Access Denied. Not an User.", Toast.LENGTH_SHORT).show();
                        }
                    } else {
                        Toast.makeText(LoginStudent.this, "User not found", Toast.LENGTH_SHORT).show();
                    }
                });
    }

    private void loginUser(String email, String password) {
        auth.signInWithEmailAndPassword(email, password)
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        Toast.makeText(LoginStudent.this, "Login Successful", Toast.LENGTH_SHORT).show();
                        startActivity(new Intent(LoginStudent.this, NoticeActivity.class));  // Change to your dashboard activity
                        finish();
                    } else {
                        Toast.makeText(LoginStudent.this, "Login Failed", Toast.LENGTH_SHORT).show();
                    }
                });
    }
}
