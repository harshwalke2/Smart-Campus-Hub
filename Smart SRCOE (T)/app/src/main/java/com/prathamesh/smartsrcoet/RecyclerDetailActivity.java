package com.prathamesh.smartsrcoet;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class RecyclerDetailActivity extends AppCompatActivity {

    // TextViews for teacher averages
    TextView tvFeedbackId, tvDate, tvClass, tvManualName, tvGoogleName;
    TextView tvTeacher1, tvTeacher2, tvTeacher3, tvTeacher4, tvTeacher5, tvTeacher6, tvTeacher7;

    // RecyclerView for detailed responses
    RecyclerView rvResponses;
    ResponseAdapter responseAdapter;

    // Questions and options arrays
    private final String[] questions = {
            "1. Do you understand lectures?",
            "2. Are you able to hear the lecture clearly?",
            "3. How do you rate the teacher's communication skills?",
            "4. Is the teacher punctual?",
            "5. Does the teacher solve doubts?",
            "6. Does the teacher encourage student participation?",
            "7. Does the teacher use real-life examples?",
            "8. How do you rate the teacher’s behavior?",
            "9. Does the teacher complete syllabus on time?",
            "10. Overall, how satisfied are you with the teacher?"
    };

    private final String[][] options = {
            {"1) Never", "2) Sometimes", "3) Often", "4) Always"},
            {"1) No", "2) Sometimes", "3) Mostly", "4) Always"},
            {"1) Poor", "2) Average", "3) Good", "4) Excellent"},
            {"1) Never", "2) Occasionally", "3) Mostly", "4) Always"},
            {"1) Never", "2) Rarely", "3) Often", "4) Always"},
            {"1) No", "2) Sometimes", "3) Mostly", "4) Always"},
            {"1) Never", "2) Rarely", "3) Mostly", "4) Always"},
            {"1) Rude", "2) Neutral", "3) Friendly", "4) Supportive"},
            {"1) No", "2) Delayed", "3) Mostly", "4) On Time"},
            {"1) Not Satisfied", "2) Average", "3) Good", "4) Excellent"}
    };

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.recycler_detail_activity);

        // Initialize views
        tvFeedbackId = findViewById(R.id.tv_feedback_id);
        tvDate = findViewById(R.id.tv_date);
        tvClass = findViewById(R.id.tv_class);
        tvManualName = findViewById(R.id.tv_manual_name);
        tvGoogleName = findViewById(R.id.tv_google_name);

        // Initialize teacher average TextViews
        tvTeacher1 = findViewById(R.id.tv_teacher1_avg);
        tvTeacher2 = findViewById(R.id.tv_teacher2_avg);
        tvTeacher3 = findViewById(R.id.tv_teacher3_avg);
        tvTeacher4 = findViewById(R.id.tv_teacher4_avg);
        tvTeacher5 = findViewById(R.id.tv_teacher5_avg);
        tvTeacher6 = findViewById(R.id.tv_teacher6_avg);
        tvTeacher7 = findViewById(R.id.tv_teacher7_avg);

        // Initialize RecyclerView
        rvResponses = findViewById(R.id.rv_responses);
        rvResponses.setLayoutManager(new LinearLayoutManager(this));

        // Bind data from intent
        bindData(getIntent());
    }

    private void bindData(Intent intent) {
        if (intent != null && intent.getExtras() != null) {
            // Extract data from intent
            String feedbackId = intent.getStringExtra("feedbackId");
            String date = intent.getStringExtra("date");
            String className = intent.getStringExtra("className"); // Get class year (3rd Year or 2nd Year)
            String manualName = intent.getStringExtra("manualName");
            String googleName = intent.getStringExtra("googleName");
            Map<String, Map<String, String>> responses = (Map<String, Map<String, String>>) intent.getSerializableExtra("responses");
            Map<String, Double> teacherAverages = (Map<String, Double>) intent.getSerializableExtra("teacherAverages");

            // Bind data to views
            tvFeedbackId.setText(feedbackId);
            tvDate.setText(date);
            tvClass.setText(className);
            tvManualName.setText(manualName);
            tvGoogleName.setText(googleName);

            // Display teacher averages
            if (teacherAverages != null) {
                // Determine the number of teachers based on the class year
                boolean isThirdYear = className.equals("3rd Year");

                // Hide the 7th TextView for 2nd-year students
                if (!isThirdYear) {
                    tvTeacher7.setVisibility(View.GONE); // Hide the 7th TextView
                } else {
                    tvTeacher7.setVisibility(View.VISIBLE); // Show the 7th TextView for 3rd-year students
                }

                // Update TextViews with teacher averages
                int teacherIndex = 0;
                for (Map.Entry<String, Double> entry : teacherAverages.entrySet()) {
                    String teacherName = entry.getKey();
                    double average = entry.getValue();

                    // Format the average to 1 decimal place
                    String formattedAverage = String.format("%.1f", average);

                    // Update the corresponding TextView based on the teacher index
                    switch (teacherIndex) {
                        case 0:
                            tvTeacher1.setText(teacherName + ": " + formattedAverage);
                            break;
                        case 1:
                            tvTeacher2.setText(teacherName + ": " + formattedAverage);
                            break;
                        case 2:
                            tvTeacher3.setText(teacherName + ": " + formattedAverage);
                            break;
                        case 3:
                            tvTeacher4.setText(teacherName + ": " + formattedAverage);
                            break;
                        case 4:
                            tvTeacher5.setText(teacherName + ": " + formattedAverage);
                            break;
                        case 5:
                            tvTeacher6.setText(teacherName + ": " + formattedAverage);
                            break;
                        case 6:
                            if (isThirdYear) {
                                tvTeacher7.setText(teacherName + ": " + formattedAverage);
                            }
                            break;
                        default:
                            Log.e("RecyclerDetailActivity", "Unknown teacher index: " + teacherIndex);
                            break;
                    }

                    teacherIndex++;
                }
            }

            // Display detailed responses
            if (responses != null && teacherAverages != null) {
                List<String> detailedResponses = new ArrayList<>();

                // Loop through each question
                for (int i = 0; i < questions.length; i++) {
                    String question = questions[i]; // Actual question text
                    detailedResponses.add(question); // Add question to the list

                    // Loop through each teacher and their response for this question
                    for (Map.Entry<String, Map<String, String>> teacherEntry : responses.entrySet()) {
                        String teacherKey = teacherEntry.getKey(); // Teacher1, Teacher2, etc.
                        Map<String, String> teacherResponses = teacherEntry.getValue();

                        // Get the selected option for this question
                        String selectedOption = teacherResponses.get("Q" + (i + 1)); // Q1, Q2, etc.
                        if (selectedOption != null) {
                            // Extract the option number (e.g., "1", "2", etc.)
                            int optionNumber = Character.getNumericValue(selectedOption.charAt(0));

                            // Get the full option text (e.g., "1) Never")
                            String optionText = options[i][optionNumber - 1];

                            // Add teacher name and selected option text
                            detailedResponses.add("   " + teacherKey + ": " + optionText);
                        }
                    }
                }

                // Set up adapter for RecyclerView
                responseAdapter = new ResponseAdapter(detailedResponses);
                rvResponses.setAdapter(responseAdapter);
            }
        }
    }

    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        bindData(intent); // Refresh data when activity is reused
    }
}