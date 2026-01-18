/*package com.prathamesh.edureview;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class MainActivity extends AppCompatActivity {
    private FirebaseFirestore db;
    private String username, userClass;

    private TextView tvQuestion;
    private Button btnNext, btnPrevious, btnSubmit;

    private final String[] questions = {
            "Do you understand the lectures?",
            "Are you able to hear the lecture clearly?",
            "How do you rate the teacher's communication skills?",
            "Is the teacher punctual?",
            "Does the teacher solve doubts?",
            "Does the teacher encourage student participation?",
            "Does the teacher use real-life examples?",
            "How do you rate the teacher’s behavior?",
            "Does the teacher complete syllabus on time?",
            "Overall, how satisfied are you with the teacher?"
    };

    private final String[][] options = {
            {"Never", "Sometimes", "Often", "Always"},
            {"No", "Sometimes", "Mostly", "Always"},
            {"Poor", "Average", "Good", "Excellent"},
            {"Never", "Occasionally", "Mostly", "Always"},
            {"Never", "Rarely", "Often", "Always"},
            {"No", "Sometimes", "Mostly", "Always"},
            {"Never", "Rarely", "Mostly", "Always"},
            {"Rude", "Neutral", "Friendly", "Supportive"},
            {"No", "Delayed", "Mostly", "On Time"},
            {"Not Satisfied", "Average", "Good", "Excellent"}
    };

    private final String[] teachers = {"Teacher1", "Teacher2", "Teacher3", "Teacher4", "Teacher5"};

    private int currentQuestionIndex = 0;
    private final Map<String, Map<String, Integer>> feedbackData = new HashMap<>();

    private MaterialButtonToggleGroup[] teacherGroups = new MaterialButtonToggleGroup[5];

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        db = FirebaseFirestore.getInstance();

        // Fetch Username & Class from Intent (Passed from Login Activity)
        /*Intent intent = getIntent();
        username = intent.getStringExtra("username");
        userClass = intent.getStringExtra("userClass");



 *
        username="prathmesh";
        userClass="3";

        tvQuestion = findViewById(R.id.tvQuestion);
        btnNext = findViewById(R.id.btnNext);
        btnPrevious = findViewById(R.id.btnPrevious);
        btnSubmit = findViewById(R.id.btnSubmit);

        // Initialize Teacher Toggle Groups
        teacherGroups[0] = findViewById(R.id.teacher1Group);
        teacherGroups[1] = findViewById(R.id.teacher2Group);
        teacherGroups[2] = findViewById(R.id.teacher3Group);
        teacherGroups[3] = findViewById(R.id.teacher4Group);
        teacherGroups[4] = findViewById(R.id.teacher5Group);

        btnNext.setOnClickListener(v -> nextQuestion());
        btnPrevious.setOnClickListener(v -> previousQuestion());
        btnSubmit.setOnClickListener(v -> submitFeedback());

        updateQuestion();
    }

    private void updateQuestion() {
        tvQuestion.setText(questions[currentQuestionIndex]);

        // Clear selection for each teacher
        for (MaterialButtonToggleGroup group : teacherGroups) {
            group.clearChecked();
        }

        // Hide submit button unless it's Q.10
        if (currentQuestionIndex == 9) {
            btnNext.setVisibility(View.GONE);
            btnSubmit.setVisibility(View.VISIBLE);
        } else {
            btnNext.setVisibility(View.VISIBLE);
            btnSubmit.setVisibility(View.GONE);
        }
    }

    private void nextQuestion() {
        if (!areAllTeachersAnswered()) {
            Toast.makeText(this, "Please select options for all teachers!", Toast.LENGTH_SHORT).show();
            return;
        }

        saveResponses();

        if (currentQuestionIndex < questions.length - 1) {
            currentQuestionIndex++;
            updateQuestion();
        }
    }

    private void previousQuestion() {
        if (currentQuestionIndex > 0) {
            currentQuestionIndex--;
            updateQuestion();
        }
    }

    private boolean areAllTeachersAnswered() {
        for (MaterialButtonToggleGroup group : teacherGroups) {
            if (group.getCheckedButtonId() == -1) {
                return false;
            }
        }
        return true;
    }

    private void saveResponses() {
        for (int i = 0; i < 5; i++) {
            int selectedId = teacherGroups[i].getCheckedButtonId();
            int selectedValue = Integer.parseInt(((MaterialButton) findViewById(selectedId)).getText().toString());

            if (!feedbackData.containsKey(teachers[i])) {
                feedbackData.put(teachers[i], new HashMap<>());
            }
            feedbackData.get(teachers[i]).put("Q" + (currentQuestionIndex + 1), selectedValue);
        }
    }

    private void submitFeedback() {
        saveResponses();

        String feedbackId = UUID.randomUUID().toString();
        Map<String, Object> finalData = new HashMap<>();
        finalData.put("username", username);
        finalData.put("class", userClass);
        finalData.put("feedbackId", feedbackId);
        finalData.put("responses", feedbackData);

        db.collection("feedback").document(feedbackId)
                .set(finalData)
                .addOnSuccessListener(aVoid -> Toast.makeText(this, "Feedback Submitted!", Toast.LENGTH_SHORT).show())
                .addOnFailureListener(e -> Toast.makeText(this, "Submission Failed!", Toast.LENGTH_SHORT).show());
    }
}
*/
package com.prathamesh.smartsrcoes;

import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.View;
import android.widget.Button;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

public class FeedbackActivity extends AppCompatActivity {
    private ScrollView scrollView;
    String date;
    private FirebaseFirestore db;
    private String googleName, manualName, userClass, email;

    private TextView tvQuestion;
    private MaterialButton btnNext, btnPrevious;
    private Button btnSubmit;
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

    private final String[] thirdYearTeachers = {
            "Pratiksha Raut (MGT)",
            "Kadambari Ghodekar (PWP)",
            "Harshada Khandre (MAD)",
            "Ajinkya Farkade (ETI)",
            "Priyanka Wagh (NIS/PHP)",
            "Neha Pavitrakar (EDE)",
            "Ajinkya Farkade (CPE)"
    };

    private final String[] secondYearTeachers = {
            "Gulnaaz Sayyad (DCN)",
            "Sachin Gaikwad (MIC)",
            "Neha Pavitrakar (JPR)",
            "Sujeet Hanchate (ESS)",
            "Priyanka Wagh (PWP)",
            "Ajinkya Farkade (UI/UX)"
    };

    private String[] teachers;
    private int currentQuestionIndex = 0;
    private final Map<String, Map<String, String>> feedbackData = new HashMap<>();

    private MaterialButtonToggleGroup[] teacherGroups = new MaterialButtonToggleGroup[7];
    private TextView[] teacherTextViews = new TextView[7];
    private TextView option1, option2, option3, option4;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_feedback);

        db = FirebaseFirestore.getInstance();

        SharedPreferences preferences = PreferenceManager.getDefaultSharedPreferences(this);
        manualName = preferences.getString("manualName", "");
        googleName = preferences.getString("googleName", "");
        userClass = preferences.getString("year", "");
        email = preferences.getString("email", "");
        date = "2025-02-03";

        tvQuestion = findViewById(R.id.tvQuestion);
        option1 = findViewById(R.id.Option1);
        option2 = findViewById(R.id.Option2);
        option3 = findViewById(R.id.Option3);
        option4 = findViewById(R.id.Option4);

        scrollView = findViewById(R.id.scrollView);

        btnNext = findViewById(R.id.btnNext);
        btnPrevious = findViewById(R.id.btnPrevious);
        btnSubmit = findViewById(R.id.btnSubmit);

        teacherTextViews[0] = findViewById(R.id.teacher1);
        teacherTextViews[1] = findViewById(R.id.teacher2);
        teacherTextViews[2] = findViewById(R.id.teacher3);
        teacherTextViews[3] = findViewById(R.id.teacher4);
        teacherTextViews[4] = findViewById(R.id.teacher5);
        teacherTextViews[5] = findViewById(R.id.teacher6);
        teacherTextViews[6] = findViewById(R.id.teacher7);

        teacherGroups[0] = findViewById(R.id.teacher1Group);
        teacherGroups[1] = findViewById(R.id.teacher2Group);
        teacherGroups[2] = findViewById(R.id.teacher3Group);
        teacherGroups[3] = findViewById(R.id.teacher4Group);
        teacherGroups[4] = findViewById(R.id.teacher5Group);
        teacherGroups[5] = findViewById(R.id.teacher6Group);
        teacherGroups[6] = findViewById(R.id.teacher7Group);
        CardView teacher7Card = findViewById(R.id.teacher7Card);

        if (userClass.equals("3rd Year")) {
            teachers = thirdYearTeachers;
        } else {
            teachers = secondYearTeachers;
            teacher7Card.setVisibility(View.GONE);
        }

        for (int i = 0; i < teachers.length; i++) {
            teacherTextViews[i].setText(teachers[i]);
            teacherGroups[i].setVisibility(View.VISIBLE);
        }

        for (int i = teachers.length; i < 7; i++) {
            teacherTextViews[i].setVisibility(View.GONE);
            teacherGroups[i].setVisibility(View.GONE);
        }

        btnNext.setOnClickListener(v -> nextQuestion());
        btnPrevious.setOnClickListener(v -> previousQuestion());
        btnSubmit.setOnClickListener(v -> submitFeedback());

        loadQuestion(currentQuestionIndex);
    }

    private void loadQuestion(int index) {
        if (index < 0 || index >= questions.length) return;

        tvQuestion.setText(questions[index]);
        option1.setText(options[index][0]);
        option2.setText(options[index][1]);
        option3.setText(options[index][2]);
        option4.setText(options[index][3]);

        for (int i = 0; i < teachers.length; i++) {
            MaterialButtonToggleGroup group = teacherGroups[i];
            group.clearChecked();

            if (feedbackData.containsKey(teachers[i])) {
                Map<String, String> teacherResponses = feedbackData.get(teachers[i]);
                if (teacherResponses.containsKey("Q" + (index + 1))) {
                    String previousValue = teacherResponses.get("Q" + (index + 1));
                    for (int j = 0; j < group.getChildCount(); j++) {
                        MaterialButton btn = (MaterialButton) group.getChildAt(j);
                        if (btn.getText().toString().equals(previousValue)) {
                            btn.setChecked(true);
                            break;
                        }
                    }
                }
            }
        }

        btnPrevious.setVisibility(index == 0 ? View.GONE : View.VISIBLE);
        btnNext.setVisibility(index == questions.length - 1 ? View.GONE : View.VISIBLE);
        btnSubmit.setVisibility(index == questions.length - 1 ? View.VISIBLE : View.GONE);
    }

    private void nextQuestion() {
        if (!areAllTeachersAnswered()) {
            Toast.makeText(this, "Please select options for all teachers!", Toast.LENGTH_SHORT).show();
            return;
        }

        saveResponses();

        if (currentQuestionIndex < questions.length - 1) {
            currentQuestionIndex++;
            loadQuestion(currentQuestionIndex);
            scrollView.smoothScrollTo(0, 0);
        }
    }

    private void previousQuestion() {
        if (currentQuestionIndex > 0) {
            currentQuestionIndex--;
            loadQuestion(currentQuestionIndex);
            scrollView.smoothScrollTo(0, 0);
        }
    }

    private boolean areAllTeachersAnswered() {
        for (int i = 0; i < teachers.length; i++) {
            if (teacherGroups[i].getCheckedButtonId() == -1) {
                return false;
            }
        }
        return true;
    }

    private void saveResponses() {
        for (int i = 0; i < teachers.length; i++) {
            int selectedId = teacherGroups[i].getCheckedButtonId();
            if (selectedId != -1) {
                MaterialButton selectedButton = findViewById(selectedId);
                String selectedText = selectedButton.getText().toString();

                feedbackData
                        .computeIfAbsent(teachers[i], k -> new HashMap<>())
                        .put("Q" + (currentQuestionIndex + 1), selectedText);
            }
        }
    }

    private void submitFeedback() {
        saveResponses();

        String uid = FirebaseAuth.getInstance().getCurrentUser().getUid();
        Map<String, Object> finalData = new HashMap<>();
        finalData.put("responses", feedbackData);
        finalData.put("date", date);

        if (googleName == null || manualName == null || userClass == null) {
            db.collection("users").document(uid)
                    .get()
                    .addOnSuccessListener(documentSnapshot -> {
                        if (documentSnapshot.exists()) {
                            if (googleName == null) {
                                googleName = documentSnapshot.getString("googleName");
                                finalData.put("googleName", googleName);
                            }
                            if (manualName == null) {
                                manualName = documentSnapshot.getString("manualName");
                                finalData.put("manualName", manualName);
                            }
                            if (userClass == null) {
                                userClass = documentSnapshot.getString("className");
                                finalData.put("className", userClass);
                            }
                            submitFeedbackWithDetails(finalData, uid);
                        } else {
                            Toast.makeText(this, "User details not found!", Toast.LENGTH_SHORT).show();
                        }
                    })
                    .addOnFailureListener(e -> {
                        Toast.makeText(this, "Failed to fetch user details!", Toast.LENGTH_SHORT).show();
                    });
        } else {
            submitFeedbackWithDetails(finalData, uid);
        }
    }

    private void submitFeedbackWithDetails(Map<String, Object> finalData, String uid) {
        finalData.put("googleName", googleName);
        finalData.put("manualName", manualName);
        finalData.put("className", userClass);
        finalData.put("gmail", email);

        Map<String, Double> teacherAverages = calculateTeacherAverages();
        finalData.put("teacherAverages", teacherAverages);

        db.collection("feedback").document(uid)
                .set(finalData)
                .addOnSuccessListener(aVoid -> {
                    Toast.makeText(this, "Feedback Submitted!", Toast.LENGTH_SHORT).show();
                    if (userClass.equals("3rd Year")) {
                        String url = "https://forms.gle/VqbN4urhTbP3iSU4A";
                        Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
                        startActivity(intent);
                    } else {
                        String url = "https://forms.gle/Ka8guLCKFe11XG8s9";
                        Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
                        startActivity(intent);
                    }

                })
                .addOnFailureListener(e -> {
                    Toast.makeText(this, "Submission Failed!", Toast.LENGTH_SHORT).show();
                });
    }

    private Map<String, Double> calculateTeacherAverages() {
        Map<String, Double> teacherAverages = new HashMap<>();
        for (String teacher : teachers) {
            if (feedbackData.containsKey(teacher)) {
                Map<String, String> teacherResponses = feedbackData.get(teacher);
                int sum = 0;
                int count = 0;

                for (String question : teacherResponses.keySet()) {
                    String selectedOption = teacherResponses.get(question);
                    int rating = extractRating(selectedOption);
                    sum += rating;
                    count++;
                }

                if (count > 0) {
                    double average = (double) sum / count;
                    teacherAverages.put(teacher, average);
                }
            }
        }
        return teacherAverages;
    }

    private int extractRating(String optionText) {
        return Character.getNumericValue(optionText.charAt(0));
    }
}
