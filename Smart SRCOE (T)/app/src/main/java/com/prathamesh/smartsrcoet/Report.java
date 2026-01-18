package com.prathamesh.smartsrcoet;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.google.firebase.Timestamp;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;

import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Report extends AppCompatActivity {
    private FirebaseFirestore db;
    private EditText etName, etDetails, etMobileNumber;
    private Button btnSubmit, btnImagePicker;
    private Spinner spinnerSubject;

    private static final int CAMERA_PERMISSION_CODE = 100;
    private static final int REQUEST_IMAGE_CAPTURE = 1;

    private String selectedSubject;
    private FirebaseAuth mAuth;
    private FusedLocationProviderClient fusedLocationClient;
    private LocationHelper locationHelper;
    private String lastKnownAddress = "";
    private double latitude, longitude;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_report);

        // Initialize Firebase & Location Services
        db = FirebaseFirestore.getInstance();
        mAuth = FirebaseAuth.getInstance();
        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this);

        // Initialize UI Components
        btnSubmit = findViewById(R.id.btnSubmitNotice);
        btnImagePicker = findViewById(R.id.btnImagePicker);
//        btnEmergency = findViewById(R.id.Emergency);  // Fixed NullPointerException
        etName = findViewById(R.id.etName);
        etDetails = findViewById(R.id.etNoticeDetails);
        etMobileNumber = findViewById(R.id.etContactDetails);
        spinnerSubject = findViewById(R.id.spinnerSubject);  // Fixed NullPointerException

        // Spinner Data & Adapter
        List<String> subjects = Arrays.asList(
                "Select Subject", "MAD", "EDE", "ETI", "PWP", "NIS", "PHP", "Event", "Holiday"
        );

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, subjects);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerSubject.setAdapter(adapter);

        // Spinner Selection Listener
        spinnerSubject.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                selectedSubject = (position == 0) ? "" : subjects.get(position);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                selectedSubject = "";
            }
        });

        // Emergency Contact Redirect
        /*btnEmergency.setOnClickListener(view ->
                startActivity(new Intent(Report.this, EmergencyActivity.class))
        );*/

        // Camera Permission Request
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.CAMERA}, CAMERA_PERMISSION_CODE);
        }

        btnImagePicker.setOnClickListener(v -> checkCameraPermission());

        // Initialize Location Helper
        locationHelper = new LocationHelper(this, (location, address) -> {
            latitude = location.getLatitude();
            longitude = location.getLongitude();
            lastKnownAddress = address;
        });

        locationHelper.requestLocation();

        // Submit Button Click Listener
        btnSubmit.setOnClickListener(v -> submitReport());
    }

    private void submitReport() {
        String name = etName.getText().toString().trim();
        String description = etDetails.getText().toString().trim();
        String mobileNumber = etMobileNumber.getText().toString().trim();

        // Validate Input
        if (TextUtils.isEmpty(name) || TextUtils.isEmpty(description)) {
            Toast.makeText(this, "All fields are required", Toast.LENGTH_SHORT).show();
            return;
        }
        if (TextUtils.isEmpty(selectedSubject)) {
            Toast.makeText(this, "Please select a subject", Toast.LENGTH_SHORT).show();
            return;
        }
        if (mobileNumber.length() < 10) {
            Toast.makeText(this, "Mobile number must be at least 10 digits", Toast.LENGTH_SHORT).show();
            return;
        }

        // Get Date & Time
        Timestamp firestoreTimestamp = Timestamp.now();
        Date date = firestoreTimestamp.toDate();
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        SimpleDateFormat timeFormat = new SimpleDateFormat("HH:mm:ss");

        String formattedDate = dateFormat.format(date);
        String formattedTime = timeFormat.format(date);

        // Report Data
        Map<String, Object> report = new HashMap<>();
        report.put("name", name);
        report.put("subject", selectedSubject);
        report.put("description", description);
        report.put("status", "pending");
        report.put("date", formattedDate);
        report.put("time", formattedTime);
        report.put("location", !TextUtils.isEmpty(lastKnownAddress) ? lastKnownAddress : "Location not available");
        report.put("latitude", latitude != 0.0 ? latitude : "Location not available");
        report.put("longitude", longitude != 0.0 ? longitude : "Location not available");
        report.put("ImgURL", null); // Placeholder for image URL

        // Save to Firebase Firestore
        db.collection("Reports").add(report)
                .addOnSuccessListener(documentReference -> {
                    documentReference.update("uid", documentReference.getId());  // Update UID
                    Toast.makeText(this, "Report Submitted Successfully", Toast.LENGTH_SHORT).show();
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(this, "Failed to Submit Report", Toast.LENGTH_SHORT).show();
                });
    }

    private void checkCameraPermission() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED) {
            openCamera();
        } else {
            Toast.makeText(this, "Camera permission is required!", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == CAMERA_PERMISSION_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                Toast.makeText(this, "Permission granted! Tap button to open camera.", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Camera permission is required!", Toast.LENGTH_LONG).show();
            }
        }
    }

    private void openCamera() {
        Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        if (takePictureIntent.resolveActivity(getPackageManager()) != null) {
            startActivityForResult(takePictureIntent, REQUEST_IMAGE_CAPTURE);
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == REQUEST_IMAGE_CAPTURE && resultCode == RESULT_OK && data != null) {
            Bundle extras = data.getExtras();
            if (extras != null) {
                Bitmap imageBitmap = (Bitmap) extras.get("data");
                if (imageBitmap != null) {
                    Toast.makeText(this, "Image captured (not uploaded)", Toast.LENGTH_SHORT).show();
                }
            }
        }
    }
}
