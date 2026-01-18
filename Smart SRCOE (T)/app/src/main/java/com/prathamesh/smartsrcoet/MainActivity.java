package com.prathamesh.smartsrcoet;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.location.Address;
import android.location.Geocoder;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.google.android.material.card.MaterialCardView;

import java.io.IOException;
import java.util.List;
import java.util.Locale;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {  // ✅ Implement OnClickListener

    MaterialCardView notice,feedback,collegeInfo,pyqs;
    FusedLocationProviderClient fusedLocationProviderClient;
    Button btnLocation;
    public static final int REQUEST_CODER = 100;
    String address, city, country, latitude, longitude;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        notice = findViewById(R.id.addEvent);
        collegeInfo = findViewById(R.id.addClub);
        feedback = findViewById(R.id.addTimetable);
        pyqs = findViewById(R.id.addCareer);
        notice.setOnClickListener(this);  // ✅ Set OnClickListener correctly
        feedback.setOnClickListener(this);  // ✅ Set OnClickListener correctly
        collegeInfo.setOnClickListener(this);  // ✅ Set OnClickListener correctly
        pyqs.setOnClickListener(this);  // ✅ Set OnClickListener correctly

        fusedLocationProviderClient = LocationServices.getFusedLocationProviderClient(this);
    }

    @Override
    public void onClick(View view) {
        if (view.getId() == R.id.addEvent) {
            Intent intent = new Intent(MainActivity.this, Report.class);
            startActivity(intent);
        }
        if (view.getId() == R.id.addTimetable) {
            Intent intent = new Intent(MainActivity.this, FeedbackActivity.class);
            startActivity(intent);
        }
        if (view.getId() == R.id.addClub) {
            Intent intent = new Intent(MainActivity.this, CollegeInfo.class);
            startActivity(intent);
        }

        if (view.getId() == R.id.addCareer) {
            Intent intent = new Intent(MainActivity.this, Cheatsheet.class);
            startActivity(intent);
        }
    }

    private void FindLocation() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            AskForPermission();
        } else {
            fusedLocationProviderClient.getLastLocation().addOnSuccessListener(location -> {
                if (location != null) {
                    Geocoder geocoder = new Geocoder(MainActivity.this, Locale.getDefault());
                    List<Address> addressesList;
                    try {
                        addressesList = geocoder.getFromLocation(location.getLatitude(), location.getLongitude(), 1);
                        if (addressesList != null && !addressesList.isEmpty()) {
                            longitude = "" + addressesList.get(0).getLongitude();
                            latitude = "" + addressesList.get(0).getLatitude();
                            address = "" + addressesList.get(0).getAddressLine(0);
                            city = "" + addressesList.get(0).getLocality();
                            Toast.makeText(MainActivity.this, longitude + " " + latitude + " " + address + " " + city, Toast.LENGTH_SHORT).show();
                        }
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
            });
        }
    }

    private void AskForPermission() {
        ActivityCompat.requestPermissions(MainActivity.this, new String[]{
                Manifest.permission.ACCESS_FINE_LOCATION
        }, REQUEST_CODER);
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        if (requestCode == REQUEST_CODER) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                FindLocation();
            } else {
                Toast.makeText(MainActivity.this, "Permission Required", Toast.LENGTH_SHORT).show();
            }
        }
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
    }
}
