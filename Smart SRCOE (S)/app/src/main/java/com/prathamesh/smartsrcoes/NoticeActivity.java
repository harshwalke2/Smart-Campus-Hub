package com.prathamesh.smartsrcoes;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.ArrayList;

public class NoticeActivity extends AppCompatActivity {
    RecyclerView recyclerView;
    ResQAdapter adapter;
    static FirebaseFirestore db;
    ArrayList<ResQModel> arrayList;
    FirebaseAuth mAuth;
    Button logoutbtn;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_notice);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        BottomNavigationView bottomNavigationView = findViewById(R.id.bottomNavigationView);
        bottomNavigationView.setSelectedItemId(R.id.navigation_notice);

        bottomNavigationView.setOnNavigationItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.navigation_timetable) {
                startActivity(new Intent(getApplicationContext(), CollegeInfoWeb.class));
                overridePendingTransition(0, 0);
                return true;
            } else if (itemId == R.id.navigation_notice) {
                return true; // Stay on the current activity
            } else if (itemId == R.id.navigation_home) {
                startActivity(new Intent(getApplicationContext(), MainActivity.class));
                overridePendingTransition(0, 0);
                return true;
            }
            return false;
        });


        requestNotificationPermission();
        logoutbtn = findViewById(R.id.logout);
        logoutbtn.setOnClickListener(v -> {
            mAuth.getInstance().signOut();
            startActivity(new Intent(NoticeActivity.this, LoginStudent.class));
            finish();
        });

        recyclerView = findViewById(R.id.recyclerview);
        arrayList = new ArrayList<>();
        adapter = new ResQAdapter(this, arrayList);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);



        db = FirebaseFirestore.getInstance();

        fetchDataFromFirestore();
    }

    public void requestNotificationPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) { // Android 13+
            if (ActivityCompat.checkSelfPermission(this, android.Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.POST_NOTIFICATIONS}, 101);
            }
        }
    }

    private void fetchDataFromFirestore() {
        db.collection("Reports")
                .addSnapshotListener((queryDocumentSnapshots, e) -> {
                    if (e != null) {
                        Toast.makeText(NoticeActivity.this, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                        Log.e("FirestoreError", e.getMessage());
                        return;
                    }

                    if(queryDocumentSnapshots==null||queryDocumentSnapshots.isEmpty()){
                        Toast.makeText(this, "no data", Toast.LENGTH_SHORT).show();
                        return;
                    }



                    ArrayList<ResQModel> tempList = new ArrayList<>();
                    for (DocumentSnapshot document : queryDocumentSnapshots) {

                        ResQModel report = document.toObject(ResQModel.class);
                        if (report != null) {
                            tempList.add(report);
                            Log.d("FirestoreData", "Fetched: " + report.getName());


                        }

                    }

                    adapter.updateData(tempList);
                });
    }

    static void deleteDataOfFirestore(String uid) {


        db.collection("Reports").document(uid).get()
                .addOnSuccessListener(documentSnapshot -> {
                    if (documentSnapshot.exists()) {
                        // Document exists, proceed with deletion
                        db.collection("Reports").document(uid)
                                .delete()
                                .addOnSuccessListener(aVoid -> Log.d("Firestoredel", "Document deleted successfully"))
                                .addOnFailureListener(e -> Log.w("Firestoredel", "Error deleting document", e));
                    } else {
                        Log.w("Firestoredel", "Document does not exist!");
                    }
                })
                .addOnFailureListener(e -> Log.w("Firestore", "Error checking document existence", e));
    }
}

