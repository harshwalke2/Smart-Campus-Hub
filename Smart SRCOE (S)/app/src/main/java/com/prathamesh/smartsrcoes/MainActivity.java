package com.prathamesh.smartsrcoes;

import static java.security.AccessController.getContext;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.ui.NavigationUI;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.elevation.SurfaceColors;

public class MainActivity extends AppCompatActivity {
    private BottomNavigationView bottomNavigationView;
    private NavController navController;
    MaterialToolbar toolbar;
    MaterialCardView contactsCardView, lostFoundCardView, previousQuestionCardView, careerServicesCardView;
//      feedback = career and services
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        bottomNavigationView = findViewById(R.id.bottomNavigationView);
        lostFoundCardView=findViewById(R.id.userLostFoundCardView);
        contactsCardView=findViewById(R.id.userContactsCardView);
        previousQuestionCardView=findViewById(R.id.userQuestionsCardView);
        careerServicesCardView=findViewById(R.id.userCareerCardView);

        contactsCardView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(MainActivity.this, TeachersContacts.class));
            }
        });


        lostFoundCardView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(MainActivity.this, UserLostFound.class));
            }
        });

        careerServicesCardView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(MainActivity.this, FeedbackActivity.class));
            }
        });

        previousQuestionCardView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(MainActivity.this, PYQs.class));
            }
        });

        bottomNavigationView.setOnItemSelectedListener(new BottomNavigationView.OnItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                int itemId = item.getItemId();

                if (itemId == R.id.navigation_timetable) {
                    startActivity(new Intent(MainActivity.this, CollegeInfoWeb.class));
                    return true;
                } else if (itemId == R.id.navigation_notice) {
                    startActivity(new Intent(MainActivity.this, NoticeActivity.class));
                    return true;
                }

                return false;
            }
        });
    }

}