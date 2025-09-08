package com.hugnh26n10ne.bestfoodapp;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.hugnh26n10ne.bestfoodapp.databinding.LayoutStartBinding;

public class StartActivity extends AppCompatActivity {

    LayoutStartBinding binding;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = LayoutStartBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.buttonNext.setOnClickListener(v->{
            Intent intent = new Intent(getApplicationContext(), Start2Activity.class);
            startActivity(intent);
        });
    }
}