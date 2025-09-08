package com.hugnh26n10ne.bestfoodapp.adapters;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.hugnh26n10ne.bestfoodapp.HomeActivity;
import com.hugnh26n10ne.bestfoodapp.database.DAO;
import com.hugnh26n10ne.bestfoodapp.database.DatabaseHandler;
import com.hugnh26n10ne.bestfoodapp.FoodDetailActivity;
import com.hugnh26n10ne.bestfoodapp.model.Category;
import com.hugnh26n10ne.bestfoodapp.model.Food;
import com.hugnh26n10ne.bestfoodapp.R;
import com.hugnh26n10ne.bestfoodapp.model.FoodSaved;
import com.hugnh26n10ne.bestfoodapp.model.FoodToCategory;

import java.util.List;

public class FoodAdapter extends RecyclerView.Adapter<FoodAdapter.ViewHolder>{

    private Context context;
    private final List<Food> foodList;
    private DAO dao;

    public FoodAdapter(Context context, List<Food> foodList) {
        this.context = context;
        this.foodList = foodList;
        this.dao = new DAO(context); // Đảm bảo context đúng kiểu trước khi khởi tạo DAO
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        private final ImageView imageFood;
        private final TextView tvFoodName, tvTypeFood;
        private CheckBox btnSavedFood;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            imageFood = itemView.findViewById(R.id.img_food);
            tvFoodName = itemView.findViewById(R.id.title_food);
            tvTypeFood = itemView.findViewById(R.id.type_food);
            btnSavedFood = itemView.findViewById(R.id.btnSavedFood);
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater
                .from(parent.getContext())
                .inflate(R.layout.food_item, parent, false);
        return new ViewHolder(view);
    }
    @Override
    public void onViewRecycled(@NonNull ViewHolder holder) {
        super.onViewRecycled(holder);
        holder.imageFood.setImageResource(R.drawable.logo);
    }
    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Food food = foodList.get(position);

        Bitmap bitmap = DatabaseHandler.convertByteArrayToBitmap(food.getImage());
        if (bitmap != null) {
            holder.imageFood.setImageBitmap(bitmap);
        } else {
            holder.imageFood.setImageResource(R.drawable.logo); // Thay placeholder_image bằng ảnh mặc định của bạn
        }
        holder.tvFoodName.setText(food.getName());
        holder.tvTypeFood.setText(dao.getCategoryByFoodId(food.getId()).getName());
        holder.btnSavedFood.setChecked(dao.getFoodSavedListByUserIdAndFoodId(HomeActivity.user.getId(),food.getId()));

        // hiển thị chi tiết FragmentFood
        holder.imageFood.setOnClickListener(v -> {
            Intent intent = new Intent(v.getContext(), FoodDetailActivity.class);
            // dùng putExtra để đẩy Id sang Fragment khác cũng là cách hay
            intent.putExtra("foodId", food.getId());
            v.getContext().startActivity(intent);
        });

        // lưu thông tin food vào danh sách chờ
        holder.btnSavedFood.setOnClickListener(v -> {
            Context context = v.getContext(); // Lấy context từ View v
            if(HomeActivity.dao.addFoodSaved(food.getId(), HomeActivity.user.getId())){
                Toast.makeText(context, "Lưu thông tin món ăn thành công!", Toast.LENGTH_SHORT).show();
            } else {
                HomeActivity.dao.deleteFoodSaved(food.getId(), HomeActivity.user.getId());
                Toast.makeText(context, "Bạn đã xóa thông tin món ăn này !", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public int getItemCount() {
        return foodList.size();
    }
}
