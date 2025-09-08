package com.hugnh26n10ne.bestfoodapp.fragments;

import android.content.Intent;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.hugnh26n10ne.bestfoodapp.FoodDetailActivity;
import com.hugnh26n10ne.bestfoodapp.HomeActivity;
import com.hugnh26n10ne.bestfoodapp.R;
import com.hugnh26n10ne.bestfoodapp.components.FoodSavedCard;
import com.hugnh26n10ne.bestfoodapp.model.Category;
import com.hugnh26n10ne.bestfoodapp.model.Food;
import com.hugnh26n10ne.bestfoodapp.model.FoodSaved;

import java.util.ArrayList;


public class YeuThichFragment extends Fragment {
    public static LinearLayout saved_container;
    private LinearLayout linearLayout_SavedFood;
    private TextView tv_SavedFood;


    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;

    public YeuThichFragment() {
        // Required empty public constructor
    }

    // TODO: Rename and change types and number of parameters
    public static YeuThichFragment newInstance(String param1, String param2) {
        YeuThichFragment fragment = new YeuThichFragment();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM1, param1);
        args.putString(ARG_PARAM2, param2);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            mParam1 = getArguments().getString(ARG_PARAM1);
            mParam2 = getArguments().getString(ARG_PARAM2);
        }

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View mainView = inflater.inflate(R.layout.fragment_yeu_thich, container, false);
        saved_container = mainView.findViewById(R.id.saved_container);
        linearLayout_SavedFood = mainView.findViewById(R.id.linearLayout_SavedFood);
        tv_SavedFood = mainView.findViewById(R.id.tv_SavedFood);

        LoadSavedCard("food");

        return mainView;
    }

    private void LoadSavedCard(String type) {
        linearLayout_SavedFood.removeAllViews();

        if (type.equals("food")) {
            ArrayList<FoodSaved> foodSavedArrayList = HomeActivity.dao.getFoodSavedListByUserId(HomeActivity.user.getId());

            if (foodSavedArrayList.size() > 0) {

                for (FoodSaved foodSaved : foodSavedArrayList) {
                    Food food = HomeActivity.dao.getFoodById(foodSaved.getId_food());
                    Category category = HomeActivity.dao.getCategoryByFoodId(food.getId());

                    FoodSavedCard savedCard = new FoodSavedCard(getContext(), food,category.getName());
                    savedCard.setOnClickListener(view -> {
                        Intent intent = new Intent(getContext(), FoodDetailActivity.class);
                        intent.putExtra("foodId", food.getId());
                        try {
                            startActivity(intent);
                        } catch (Exception e) {
                            Toast.makeText(getContext(), "Không thể hiển thị thông tin!", Toast.LENGTH_SHORT).show();
                        }
                    });

                    linearLayout_SavedFood.addView(savedCard);
                }

            }
        } else {
            linearLayout_SavedFood.addView(getView());
        }
    }
}