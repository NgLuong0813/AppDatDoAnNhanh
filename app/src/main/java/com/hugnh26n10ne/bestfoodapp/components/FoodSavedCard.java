package com.hugnh26n10ne.bestfoodapp.components;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.hugnh26n10ne.bestfoodapp.HomeActivity;
import com.hugnh26n10ne.bestfoodapp.R;
import com.hugnh26n10ne.bestfoodapp.database.DAO;
import com.hugnh26n10ne.bestfoodapp.database.DatabaseHandler;
import com.hugnh26n10ne.bestfoodapp.fragments.YeuThichFragment;
import com.hugnh26n10ne.bestfoodapp.model.Food;

@SuppressLint("ViewConstructor")
public class FoodSavedCard extends LinearLayout implements BaseComponent {
    private final String type;
    private final Food food;
    private ImageView image;
    private TextView tvName, tvType, tvUser;
    private Button btnDelete;
    private DAO dao;

    public FoodSavedCard(Context context, Food food, String tvType) {
        super(context);
        dao = new DAO(getContext());
        this.food = food;
        this.type = tvType;
        initControl(context);
    }

    @Override
    public void initUI() {
        dao = new DAO(getContext());
        image = findViewById(R.id.imageSavedFood);
        tvName = findViewById(R.id.tvFoodNameSaved);
        tvType = findViewById(R.id.tvTypeFoodSaved);
        tvUser = findViewById(R.id.tvUserFoodSaved);
        btnDelete = findViewById(R.id.btnDeleteSaveCardItem);
    }

    @Override
    public void initControl(Context context) {
        LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        inflater.inflate(R.layout.food_card_item, this);

        initUI();

        btnDelete.setOnClickListener(view -> {
            AlertDialog.Builder dialog = new AlertDialog.Builder(getContext());
            dialog.setMessage("Bạn có muốn xóa món " + food.getName() + " không?");
            dialog.setPositiveButton("Có", (dialogInterface, i) -> {
                HomeActivity.dao.deleteFoodSaved(food.getId(), HomeActivity.user.getId());
                YeuThichFragment.saved_container.removeView(this);
                Intent intent = new Intent(getContext(), HomeActivity.class);
                intent.putExtra("request", "yeuThich");
                getContext().startActivity(intent);
            });
            dialog.setNegativeButton("Không", (dialogInterface, i) -> {
            });
            dialog.show();

        });
        // Set information for cart card
        image.setImageBitmap(DatabaseHandler.convertByteArrayToBitmap(food.getImage()));
        tvName.setText(food.getName());
        tvType.setText(type);
        tvUser.setText(HomeActivity.user.getName());
    }
}
