package com.hugnh26n10ne.bestfoodapp;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.hugnh26n10ne.bestfoodapp.databinding.LayoutStart3Binding;

public class Start3Activity extends AppCompatActivity {
    LayoutStart3Binding binding;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = LayoutStart3Binding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.buttonNext.setOnClickListener(v->{
            Intent intent = new Intent(getApplicationContext(), Start4Activity.class);
            startActivity(intent);
        });

    }
}