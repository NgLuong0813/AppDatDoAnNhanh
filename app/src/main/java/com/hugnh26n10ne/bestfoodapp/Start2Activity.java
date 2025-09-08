package com.hugnh26n10ne.bestfoodapp;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.hugnh26n10ne.bestfoodapp.databinding.LayoutStart2Binding;

public class Start2Activity extends AppCompatActivity {

    LayoutStart2Binding binding;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = LayoutStart2Binding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.buttonNext.setOnClickListener(v->{
           Intent intent = new Intent(getApplicationContext(), Start3Activity.class);
           startActivity(intent);
        });
    }
}