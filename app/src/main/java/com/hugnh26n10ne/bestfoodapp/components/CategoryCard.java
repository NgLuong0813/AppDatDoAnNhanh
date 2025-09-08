package com.hugnh26n10ne.bestfoodapp.components;

import android.content.Context;
import android.view.LayoutInflater;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.hugnh26n10ne.bestfoodapp.R;
import com.hugnh26n10ne.bestfoodapp.database.DatabaseHandler;
import com.hugnh26n10ne.bestfoodapp.databinding.CategoryItemBinding;
import com.hugnh26n10ne.bestfoodapp.model.Category;

public class CategoryCard extends LinearLayout implements BaseComponent  {
    Category category;
    TextView name;
    ImageView img_url;

    public CategoryCard(Context context, Category category) {
        super(context);
        this.category = category;
        initControl(context);
    }

    public CategoryCard(Context context) {
        super(context);
        initControl(context);
    }

    @Override
    public void initUI() {
        name = findViewById(R.id.titleCategoryCard);
        img_url = findViewById(R.id.iconCategoryCard);
    }

    @Override
    public void initControl(Context context) {
        LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        inflater.inflate(R.layout.category_item, this);
        initUI();

        name.setText(category.getName());
        img_url.setImageBitmap(DatabaseHandler.convertByteArrayToBitmap(category.getImage()));
    }
}
