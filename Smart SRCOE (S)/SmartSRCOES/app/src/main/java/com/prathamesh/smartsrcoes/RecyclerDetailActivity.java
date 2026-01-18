package com.prathamesh.smartsrcoes;

import static com.prathamesh.smartsrcoes.MainActivity.deleteDataOfFirestore;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.text.method.ScrollingMovementMethod;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.firestore.FirebaseFirestore;
import com.squareup.picasso.Picasso;

public class RecyclerDetailActivity extends AppCompatActivity {

    TextView status, type, location, date, time, name, contact, description;
    ImageView image;
    Button approve, decline;
    String uid,img_url;
    FirebaseFirestore db = FirebaseFirestore.getInstance();
RecyclerView rv;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.recycler_detail_activity);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        status = findViewById(R.id.tv1);
        type = findViewById(R.id.tv2);
        location = findViewById(R.id.tv3);
        date = findViewById(R.id.tv4);
        time = findViewById(R.id.tv5);
        name = findViewById(R.id.tv6);
        contact = findViewById(R.id.tv7);
        description = findViewById(R.id.tv8);

        image = findViewById(R.id.iv1);

        approve = findViewById(R.id.btn1);
        decline = findViewById(R.id.btn2);

        Intent intent = getIntent();
        description.setVerticalScrollBarEnabled(true);
        description.setMovementMethod(new ScrollingMovementMethod());
        description.setMaxLines(3);
        description.setText(intent.getStringExtra("description"));
        //RECEIVED DATA


        if (intent != null && intent.getExtras() != null) {
            status.setText(intent.getStringExtra("status"));
            type.setText(intent.getStringExtra("type"));
            location.setText(intent.getStringExtra("location"));
            Log.d("location", location.getText().toString());
            date.setText(intent.getStringExtra("date"));
            time.setText(intent.getStringExtra("time"));
            name.setText(intent.getStringExtra("name"));
            contact.setText(intent.getStringExtra("contact"));

            uid = intent.getStringExtra("uid");
            img_url = intent.getStringExtra("image_url");
            loadImageWithPicasso(img_url,image);
        }





        approve.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Toast.makeText(RecyclerDetailActivity.this, "approved", Toast.LENGTH_SHORT).show();
            }
        });
        decline.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                deleteDataOfFirestore(uid);
                status.setText("Rejected");

                finish();

            }
        });


    }


    public void loadImageWithPicasso(String imageUrl, ImageView imageView) {
        Picasso.get()
                .load(imageUrl)

                .into(imageView);
    }

}




