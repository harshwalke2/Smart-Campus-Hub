package com.prathamesh.smartsrcoes;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.firestore.FirebaseFirestore;
import com.squareup.picasso.Picasso;

public class RecyclerDetailActivity extends AppCompatActivity {

    TextView contact,tv_status, tv_name, tv_location, tv_date, tv_time, tv_subject, tv_description;
    ImageView iv_notice_image;
    String uid, img_url;
    FirebaseFirestore db = FirebaseFirestore.getInstance();

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.recycler_detail_activity);


        // Initializing views based on XML layout
        tv_name = findViewById(R.id.tv_reported_by);
//        tv_location = findViewById(R.id.tv_location);
        tv_date = findViewById(R.id.tv_date);
        tv_time = findViewById(R.id.tv_time);
        tv_subject = findViewById(R.id.tv_subject);
        tv_description = findViewById(R.id.tv_description);
        iv_notice_image = findViewById(R.id.iv_notice_image);
        contact = findViewById(R.id.tv_contact);

        // Receiving data from Intent
        Intent intent = getIntent();
        if (intent != null && intent.getExtras() != null) {
//            tv_status.setText(intent.getStringExtra("status"));  // Status of the notice
            tv_name.setText(intent.getStringExtra("name"));  // Reporter's name
//            tv_location.setText(intent.getStringExtra("location"));  // Location of incident
            tv_date.setText(intent.getStringExtra("date"));  // Date of report
            tv_time.setText(intent.getStringExtra("time"));  // Time of report
            tv_subject.setText(intent.getStringExtra("subject"));  // Notice subject
            tv_description.setText(intent.getStringExtra("description"));  // Detailed description
            contact.setText(intent.getStringExtra("contact"));

            // Fetching image URL
            uid = intent.getStringExtra("uid");
            img_url = intent.getStringExtra("image_url");

            // Load image with Picasso
            loadImageWithPicasso(img_url, iv_notice_image);
        }
    }

    public void loadImageWithPicasso(String imageUrl, ImageView imageView) {
        if (imageUrl != null && !imageUrl.isEmpty()) {
            Picasso.get().load(imageUrl).into(imageView);
        } else {
            imageView.setImageResource(R.drawable.mumbai); // Use a default image
        }
    }

}
