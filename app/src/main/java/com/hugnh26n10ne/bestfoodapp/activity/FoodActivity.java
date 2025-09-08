package com.hugnh26n10ne.bestfoodapp.activity;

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
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.hugnh26n10ne.bestfoodapp.HomeActivity;
import com.hugnh26n10ne.bestfoodapp.R;
import com.hugnh26n10ne.bestfoodapp.adapters.FoodAdapter;

import java.util.Objects;

public class FoodActivity extends AppCompatActivity {
    private ImageView image_back;
    private TextView tv_NameCategory;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_layout_food);

        Intent intent = getIntent();
        Integer categoryId = intent.getIntExtra("categoryId", -1);
        String request = intent.getStringExtra("foodRequest");

        image_back = findViewById(R.id.image_back);
        image_back.setOnClickListener(v -> {
            finish();
        });
        tv_NameCategory = findViewById(R.id.tv_NameCategory);
        // Khởi tạo RecyclerView và hiển thị danh sách Món ăn mới


        if(categoryId != -1){
            RecyclerView recyclerView = getWindow().getDecorView().getRootView().findViewById(R.id.recyclerView_Food);
            tv_NameCategory.setText(HomeActivity.dao.getCategoryById(categoryId).getName());
            GridLayoutManager gridLayoutManager = new GridLayoutManager(this, 2);
            FoodAdapter foodAdapter = new FoodAdapter(this, HomeActivity.dao.getFoodByCategory(HomeActivity.dao.getCategoryById(categoryId)));
            recyclerView.setLayoutManager(gridLayoutManager);
            recyclerView.setAdapter(foodAdapter);
        }else{
            if(request.equals("allFood")){
                tv_NameCategory.setText("Các Món Ăn");
                RecyclerView recyclerView = getWindow().getDecorView().getRootView().findViewById(R.id.recyclerView_Food);
                GridLayoutManager gridLayoutManager = new GridLayoutManager(this, 2);
                FoodAdapter foodAdapter = new FoodAdapter(this, HomeActivity.dao.getFoodLists());
                recyclerView.setLayoutManager(gridLayoutManager);
                recyclerView.setAdapter(foodAdapter);
            }
        }


    }
}