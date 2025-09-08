package com.hugnh26n10ne.bestfoodapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import com.hugnh26n10ne.bestfoodapp.database.DAO;
import com.hugnh26n10ne.bestfoodapp.database.DatabaseHandler;
import com.hugnh26n10ne.bestfoodapp.model.Food;

public class FoodDetailActivity extends AppCompatActivity {

    private ImageView imageFood, btn_back, btn_share, btn_search;
    private TextView tv_NameFood, tv_NameAuthor, tv_Country, tv_time_cook, tv_time_up, tv_rating, tv_count_rating, tv_intro, tv_ingredient, tv_intruments, tv_recipe, tv_final_products;
    private CheckBox btnSavedFood;

    public static Integer userID;
    private DAO dao;    // kết nối với CSDL
    public Integer foodId;
    public Intent intent_get_data;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_layout_food_detail);

        dao = new DAO(this);
        intent_get_data = getIntent();

        initializeUI();
        referenceComponent();
        LoadData();
    }


    public void initializeUI() {
        // initUI
        imageFood = findViewById(R.id.image_food);
        tv_NameFood = findViewById(R.id.tv_NameFood);
        tv_NameAuthor = findViewById(R.id.tv_NameAuthor);
        tv_Country = findViewById(R.id.tv_Country);
        tv_time_cook = findViewById(R.id.tv_time_cook);
        tv_time_up = findViewById(R.id.tv_time_up);
        tv_rating = findViewById(R.id.tv_rating);
        tv_count_rating = findViewById(R.id.tv_count_rating);
        tv_intro = findViewById(R.id.tv_intro_content);
        tv_ingredient = findViewById(R.id.tv_ingredient_content);
        tv_intruments = findViewById(R.id.tv_instruments_content);
        tv_recipe = findViewById(R.id.tv_recipe_content);
        tv_final_products = findViewById(R.id.tv_final_content);

        btnSavedFood = findViewById(R.id.btnSavedFood);

        btn_back = findViewById(R.id.btn_back);
        btn_share = findViewById(R.id.btn_share);
        btn_search = findViewById(R.id.btn_search);
        foodId = intent_get_data.getIntExtra("foodId", -1);
        btnSavedFood.setChecked(dao.getFoodSavedListByUserIdAndFoodId(HomeActivity.user.getId(),foodId));


    }

    public void referenceComponent() {
        // Quay lại layout trc đó
        findViewById(R.id.btn_back).setOnClickListener(view -> {
//            Intent intent = new Intent(FoodDetailActivity.this, HomeActivity.class);
//            startActivity(intent);

            finish();
        });

        btnSavedFood.setOnClickListener(v -> {
            saveFood();
        });

    }
    private void saveFood() {
        boolean addFoodSaved;
        addFoodSaved = dao.addFoodSaved(foodId, userID);

        if (addFoodSaved) {
            Toast.makeText(this, getResources().getString(R.string.luumonan), Toast.LENGTH_SHORT).show();
        } else {
            HomeActivity.dao.deleteFoodSaved(foodId, HomeActivity.user.getId());
            Toast.makeText(this, getResources().getString(R.string.thongtindaxoa), Toast.LENGTH_SHORT).show();
        }
    }

    // load để đẩy tất cả thông tin về sản phẩm lên
    public void LoadData() {

        Food food = (Food) dao.getFoodById(foodId);
        assert food != null;

        // Set information: đẩy lên các thông tin cơ bản (tên, miêu tả, ảnh)
        imageFood.setImageBitmap(DatabaseHandler.convertByteArrayToBitmap(food.getImage()));
        tv_NameFood.setText(food.getName());
        tv_NameAuthor.setText(HomeActivity.user.getName());
        tv_Country.setText("Việt Nam");
        tv_time_cook.setText("25 Phút");
        tv_time_up.setText("25 Phút");
        tv_rating.setText("4.3");
        tv_count_rating.setText("(+3k rating)");
        tv_intro.setText(food.getIntro());
        tv_ingredient.setText(food.getIngredient());
        tv_intruments.setText(food.getInstruments());
        tv_recipe.setText(food.getRecipe());
        tv_final_products.setText(food.getFinal_product());

    }

}
