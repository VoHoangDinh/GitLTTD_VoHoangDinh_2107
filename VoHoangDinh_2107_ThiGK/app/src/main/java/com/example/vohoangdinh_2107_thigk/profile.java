package com.example.vohoangdinh_2107_thigk;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class profile extends AppCompatActivity {
    private TextView tvUserName_2107;
    private TextView tvPassword_2107;
    private Button btnBack_2107;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.manhinh2_layout);

        tvUserName_2107 = findViewById(R.id.tvUserName);
        tvPassword_2107 = findViewById(R.id.tvPassword);
        btnBack_2107 = findViewById(R.id.btnBack);
        String name = getIntent().getStringExtra("name");
        tvUserName_2107.setText(name);

        String password = getIntent().getStringExtra("password");
        tvPassword_2107.setText(password);
        btnBack_2107.setOnClickListener(new View.OnClickListener(){
           @Override
            public void onClick(View v){
               Intent intent = new Intent(profile.this, Login.class);
               startActivity(intent);
           }
        });

    }
}
