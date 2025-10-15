package com.example.vohoangdinh_2107_thigk;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Login extends AppCompatActivity {
    private EditText edtUserName_2107;
    private EditText edtPassWord_2107;
    private Button btnDangNhap_2107;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        edtUserName_2107 = findViewById(R.id.edtUserName);
        edtPassWord_2107 = findViewById(R.id.edtPassword);
        btnDangNhap_2107 = findViewById(R.id.btnDangNhap);

        btnDangNhap_2107.setOnClickListener(new View.OnClickListener(){
           @Override
           public void onClick(View v){
               String name= edtUserName_2107.getText().toString().trim();
               String password= edtPassWord_2107.getText().toString().trim();
               Intent intent = new Intent(Login.this, profile.class);
               intent.putExtra("name", name);
               intent.putExtra("password", password);
               startActivity(intent);
           }
        });
    }
}