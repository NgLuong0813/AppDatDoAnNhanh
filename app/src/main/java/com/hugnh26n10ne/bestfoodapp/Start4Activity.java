package com.hugnh26n10ne.bestfoodapp;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.hugnh26n10ne.bestfoodapp.databinding.LayoutStart4Binding;

public class Start4Activity extends AppCompatActivity {

    LayoutStart4Binding binding;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = LayoutStart4Binding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.buttonDangnhap.setOnClickListener(v->{
            Intent intent = new Intent(getApplicationContext(), DangNhapActivity.class);
            startActivity(intent);
        });

        binding.buttonDangki.setOnClickListener(v->{
            Intent intent = new Intent(getApplicationContext(), DangKyActivity.class);
            startActivity(intent);
        });
    }
}