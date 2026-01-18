package com.prathamesh.smartsrcoet;

import android.Manifest;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.ArrayList;

public class FeedbackActivity extends AppCompatActivity {

    // UI Components
    private RecyclerView recyclerView;
    private EditText searchEditText;
    private Button logoutBtn;

    // Adapter and Data
    private FeedbackAdapter adapter;
    private final ArrayList<FeedbackModel> allItems = new ArrayList<>(); // Full list of items
    private final ArrayList<FeedbackModel> filteredItems = new ArrayList<>(); // Filtered list for display

    // Firebase
    private FirebaseFirestore db;
    private FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_feedback);

        // Edge-to-edge setup
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        initializeComponents();
        setupRecyclerView();
        setupSearch();
        setupFirestoreListener();
        requestNotificationPermission();
    }

    private void initializeComponents() {
        db = FirebaseFirestore.getInstance();
        mAuth = FirebaseAuth.getInstance();
        recyclerView = findViewById(R.id.recyclerview);
        searchEditText = findViewById(R.id.searchEditText);
        logoutBtn = findViewById(R.id.logout);

        logoutBtn.setOnClickListener(v -> {
            mAuth.signOut();
            Toast.makeText(this, "Logged out successfully", Toast.LENGTH_SHORT).show();
            finish();
        });
    }

    private void setupRecyclerView() {
        adapter = new FeedbackAdapter(this, filteredItems); // Use filteredItems for display
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);
        recyclerView.setHasFixedSize(true);
    }

    private void setupSearch() {
        searchEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterItems(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });
    }

    private void setupFirestoreListener() {
        db.collection("feedback")
                .addSnapshotListener((snapshots, error) -> {
                    if (error != null) {
                        Log.e("Firestore", "Listen failed: ", error);
                        Toast.makeText(this, "Error loading data", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    allItems.clear();
                    for (DocumentSnapshot doc : snapshots) {
                        FeedbackModel item = doc.toObject(FeedbackModel.class);
                        if (item != null) {
                            item.setFeedbackId(doc.getId());
                            allItems.add(item);
                        }
                    }
                    filterItems(searchEditText.getText().toString()); // Reapply filter after data load
                    Log.d("Firestore", "Loaded " + allItems.size() + " items");
                });
    }

    private void filterItems(String query) {
        filteredItems.clear(); // Clear the filtered list
        String cleanQuery = query.toLowerCase().trim();

        if (cleanQuery.isEmpty()) {
            // If the query is empty, show all items
            filteredItems.addAll(allItems);
        } else {
            // Filter items based on the query
            for (FeedbackModel item : allItems) {
                if (item.getManualName().toLowerCase().contains(cleanQuery) ||
                        item.getClassName().toLowerCase().contains(cleanQuery)) {
                    filteredItems.add(item);
                }
            }
        }
        adapter.notifyDataSetChanged(); // Notify the adapter of data changes
    }

    private void requestNotificationPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ActivityCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS)
                    != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(this,
                        new String[]{Manifest.permission.POST_NOTIFICATIONS}, 101);
            }
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == 101) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                Toast.makeText(this, "Notifications enabled", Toast.LENGTH_SHORT).show();
            }
        }
    }
}