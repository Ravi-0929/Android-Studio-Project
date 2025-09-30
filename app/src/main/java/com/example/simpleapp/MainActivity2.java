package com.example.simpleapp;

import android.content.Intent;
import android.graphics.Color;
import android.media.Image;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity2 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main2);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        LinearLayout layout2 = findViewById(R.id.layout2);
        ImageView img = findViewById(R.id.ravi);
        Switch switch1 = findViewById(R.id.switch1);
        Button back = findViewById(R.id.back);
        TextView textview = findViewById(R.id.textView);

        img.setOnClickListener(V ->{
            Toast.makeText(this, "Image Clicked", Toast.LENGTH_SHORT).show();
        });

        back.setOnClickListener(V ->{
           Intent intent2 = new Intent(MainActivity2.this,MainActivity.class);
             startActivity(intent2);
             finish();

        });

        switch1.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(@NonNull CompoundButton buttonView, boolean isChecked) {
                if(isChecked){
                    layout2.setBackgroundColor(Color.BLACK);
                    switch1.setTextColor(Color.WHITE);
                    textview.setTextColor(Color.WHITE);
                }else {
                    layout2.setBackgroundColor(Color.WHITE);
                }
            }
        });

    }
}