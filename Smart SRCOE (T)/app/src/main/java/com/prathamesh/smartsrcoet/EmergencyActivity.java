package com.prathamesh.smartsrcoet;

import android.os.Bundle;
import android.widget.QuickContactBadge;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class EmergencyActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_emerg_cont);
        QuickContactBadge ambulance = (QuickContactBadge) findViewById(R.id.Ambulance);
        ambulance.assignContactFromPhone("102", true);
        QuickContactBadge police = (QuickContactBadge) findViewById(R.id.Police);
        police.assignContactFromPhone("100", true);
        QuickContactBadge disastermanagement = (QuickContactBadge) findViewById(R.id.DisasterManagement);
        disastermanagement.assignContactFromPhone("108", true);
        QuickContactBadge fire = (QuickContactBadge) findViewById(R.id.Fire);
        fire.assignContactFromPhone("101",true);

    }
}