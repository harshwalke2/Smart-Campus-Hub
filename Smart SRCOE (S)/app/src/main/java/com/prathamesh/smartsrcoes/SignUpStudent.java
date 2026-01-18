package com.prathamesh.smartsrcoes;

import static android.content.ContentValues.TAG;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

public class SignUpStudent extends AppCompatActivity {

    private FirebaseAuth auth;
    private EditText emailET, passwordET;
    private Button registerBtn;
    private TextView logRedirect;
    FirebaseFirestore db = FirebaseFirestore.getInstance();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup_student);

        auth = FirebaseAuth.getInstance();

        emailET = findViewById(R.id.sup_email);
        passwordET = findViewById(R.id.sup_pass);
        registerBtn = findViewById(R.id.sup_button);
        logRedirect = findViewById(R.id.log_Redirect);

        registerBtn.setOnClickListener(v -> {
            String email = emailET.getText().toString();
            String password = passwordET.getText().toString();

            if (TextUtils.isEmpty(email) || TextUtils.isEmpty(password)) {
                Toast.makeText(SignUpStudent.this, "All fields required", Toast.LENGTH_SHORT).show();
                return;
            }

            auth.createUserWithEmailAndPassword(email, password)
                    .addOnCompleteListener(task -> {
                        if (task.isSuccessful()) {
                            Map<String, Object> user = new HashMap<>();
                            user.put("Uid",auth.getUid());
                            user.put("Email", email);
                            user.put("Area", "Pune");
                            user.put("Role", "User");
                            db.collection("users").document(auth.getUid())
                                    .set(user)
                                    .addOnSuccessListener(new OnSuccessListener<Void>() {
                                        @Override
                                        public void onSuccess(Void unused) {
                                            Log.d(TAG, "User details added successfully with UID: " + auth.getUid());
                                        }
                                    })
                                    .addOnFailureListener(new OnFailureListener() {
                                        @Override
                                        public void onFailure(@NonNull Exception e) {
                                            Log.w(TAG, "Error adding document", e);
                                        }
                                    });

                            Toast.makeText(SignUpStudent.this, "User Registered", Toast.LENGTH_SHORT).show();
                            startActivity(new Intent(SignUpStudent.this, LoginStudent.class));
                            finish();
                        } else {
                            Toast.makeText(SignUpStudent.this, "Registration Failed", Toast.LENGTH_SHORT).show();
                        }
                    });


        });

        logRedirect.setOnClickListener(v -> startActivity(new Intent(SignUpStudent.this, LoginStudent.class)));
    }
}
