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
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;
import com.google.firebase.storage.UploadTask;

import java.io.ByteArrayOutputStream;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class Report extends AppCompatActivity {
    private FirebaseFirestore db;
    private EditText etName, etDetails,etMobileNumber;
    private String strLocation;
    private static final int LOCATION_PERMISSION_REQUEST_CODE = 1;
    private FirebaseAuth mAuth;
    private FusedLocationProviderClient fusedLocationClient;
    private Button btnSubmit,btnImagePicker, btnEmergency;

    private LocationHelper locationHelper;
    private String lastKnownAddress = "";
    private double latitude, longitude;
    private static final int REQUEST_IMAGE_CAPTURE = 1;
    private static final int CAMERA_PERMISSION_CODE = 100;
    String downloadUrl;
    Map<String, Object> imageData = new HashMap<>();
    private Spinner spinnerDisasterType;

    private String selectedDisaster;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_report);

        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this);
        btnSubmit = findViewById(R.id.btnSubmit);
        btnImagePicker = findViewById(R.id.btnImagePicker);
        etName = findViewById(R.id.etName);
        etDetails = findViewById(R.id.etDetails);
        etMobileNumber = findViewById(R.id.etMobileNumber);
        btnEmergency = findViewById(R.id.Emergency);
        db = FirebaseFirestore.getInstance();
        mAuth = FirebaseAuth.getInstance();
// Initialize Spinner
        spinnerDisasterType = findViewById(R.id.spinnerDisasterType);

        // List of disaster types
        List<String> disasterTypes = Arrays.asList(
                "Select Disaster Type",  // Default prompt
                "Earthquake",
                "Flood",
                "Hurricane",
                "Tornado",
                "Wildfire",
                "Landslide",
                "Tsunami",
                "Drought",
                "Volcanic Eruption"
        );


        //Emergency Contacts Redirect
        btnEmergency.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
            startActivity(new Intent(Report.this, EmergencyActivity.class));
            }
        });

        // Create ArrayAdapter
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, disasterTypes);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

        // Set adapter to Spinner
        spinnerDisasterType.setAdapter(adapter);

        // Handle item selection
        spinnerDisasterType.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (position != 0) { // Avoid showing toast for the default prompt
                    selectedDisaster = disasterTypes.get(position);
                    Toast.makeText(Report.this, "Selected: " + selectedDisaster, Toast.LENGTH_SHORT).show();

                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                // Optional: Handle case when nothing is selected
            }
        });

        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.CAMERA}, CAMERA_PERMISSION_CODE);
        }
        btnImagePicker.setOnClickListener(v -> checkCameraPermission());
        locationHelper = new LocationHelper(this, (location, address) -> {
            latitude = location.getLatitude();
            longitude = location.getLongitude();
            lastKnownAddress = address;
        });

        locationHelper.requestLocation();
        btnSubmit.setEnabled(true);
        btnSubmit.setOnClickListener(v -> {
            String description = etDetails.getText().toString();
            String name = etName.getText().toString();

            if (TextUtils.isEmpty(name) || TextUtils.isEmpty(description)) {
                Toast.makeText(Report.this, "All fields required", Toast.LENGTH_SHORT).show();
                return;
            }


            locationHelper.requestLocation();
            Timestamp firestoreTimestamp = Timestamp.now(); // Get Firestore timestamp
            Date date = firestoreTimestamp.toDate(); // Convert to Date

            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
            SimpleDateFormat timeFormat = new SimpleDateFormat("HH:mm:ss");

            String formattedDate = dateFormat.format(date);
            String formattedTime = timeFormat.format(date);

            String mobileNumber = etMobileNumber.getText().toString().trim();

            if (mobileNumber.length() < 10) {
                // Show an error message
                Toast.makeText(Report.this, "Mobile number must be at least 10 digits", Toast.LENGTH_SHORT).show();
            }

            Map<String, Object> report = new HashMap<>();
            report.put("name", name);
            report.put("disasterType", selectedDisaster);
            report.put("description", description);
            report.put("status", "pending");
            report.put("date", formattedDate);
            report.put("time", formattedTime);
            report.put("location", !TextUtils.isEmpty(lastKnownAddress) ? lastKnownAddress : "Location not available");
            report.put("latitude", latitude != 0.0 ? latitude : "Location not available");
            report.put("longitude", longitude != 0.0 ? longitude : "Location not available");
            if (downloadUrl != null && !downloadUrl.isEmpty()) {
                report.put("ImgURL", downloadUrl);
            } else {
                report.put("ImgURL", downloadUrl=null); // Optional: Add default text or leave this out
            }

            db.collection("Reports").add(report)
                    .addOnSuccessListener(documentReference ->{
                        String uid=documentReference.getId();
                        documentReference.update("uid",uid);
                            Toast.makeText(Report.this, "Report Submitted", Toast.LENGTH_SHORT).show();
                    })
                    .addOnFailureListener(e ->
                            Toast.makeText(Report.this, "Failed to Submit Report", Toast.LENGTH_SHORT).show());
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
                    uploadImageToFirebaseStorage(imageBitmap); // Upload to Firebase Storage
                } else {
                    Toast.makeText(this, "Failed to capture image", Toast.LENGTH_SHORT).show();
                }
            }
        }
    }
    private void uploadImageToFirebaseStorage(Bitmap imageBitmap) {
        // Initialize Firebase Storage
        FirebaseStorage storage = FirebaseStorage.getInstance();
        StorageReference storageRef = storage.getReference();

        // Create a unique filename
        String imageFileName = "images/" + UUID.randomUUID().toString() + ".jpg";
        StorageReference imageRef = storageRef.child(imageFileName);

        // Convert Bitmap to ByteArray
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        imageBitmap.compress(Bitmap.CompressFormat.JPEG, 100, baos);
        byte[] data = baos.toByteArray();

        // Upload image to Firebase Storage
        UploadTask uploadTask = imageRef.putBytes(data);
        uploadTask.addOnSuccessListener(taskSnapshot -> {
            // Get the download URL
            imageRef.getDownloadUrl().addOnSuccessListener(uri -> {
                 downloadUrl = uri.toString();

                Toast.makeText(Report.this, "Image uploaded successfully!", Toast.LENGTH_SHORT).show();
                btnSubmit.setEnabled(true);
            });
        }).addOnFailureListener(e ->
                Toast.makeText(Report.this, "Image upload failed!", Toast.LENGTH_SHORT).show());
    }
}
