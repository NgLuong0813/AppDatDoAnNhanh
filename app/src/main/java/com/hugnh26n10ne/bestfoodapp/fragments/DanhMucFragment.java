package com.hugnh26n10ne.bestfoodapp.fragments;

import android.content.Intent;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridLayout;
import android.widget.SearchView;
import android.widget.Toast;

import com.hugnh26n10ne.bestfoodapp.HomeActivity;
import com.hugnh26n10ne.bestfoodapp.R;
import com.hugnh26n10ne.bestfoodapp.activity.FoodActivity;
import com.hugnh26n10ne.bestfoodapp.components.CategoryCard;
import com.hugnh26n10ne.bestfoodapp.model.Category;

import java.util.ArrayList;


public class DanhMucFragment extends Fragment {

    GridLayout danhMucContainer;
    SearchView search_bar;

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;

    public DanhMucFragment() {
        // Required empty public constructor
    }

    // TODO: Rename and change types and number of parameters
    public static DanhMucFragment newInstance(String param1, String param2) {
        DanhMucFragment fragment = new DanhMucFragment();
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
        View mainView = inflater.inflate(R.layout.fragment_danh_muc, container, false);
        danhMucContainer = mainView.findViewById(R.id.danhMucContainer);
        search_bar = mainView.findViewById(R.id.search_bar);
        LoadDanhMuc();
        setupSearchBar();

        return mainView;
    }

    private void LoadDanhMuc(){
        danhMucContainer.removeAllViews();

        ArrayList<Category> categoryLists;
        categoryLists = HomeActivity.dao.getCategoryList();
        if (!categoryLists.isEmpty()){
            for (Category category: categoryLists) {
                CategoryCard categoryCard = new CategoryCard(requireContext(), category);
                categoryCard.setOnClickListener(v -> {
                    Intent intent = new Intent(requireContext(), FoodActivity.class);
                    intent.putExtra("categoryId", category.getId());
                    try {
                        startActivity(intent);
                    } catch (Exception e) {
                        Toast.makeText(getContext(), "Không thể hiển thị thông tin!", Toast.LENGTH_SHORT).show();
                    }

                });
                danhMucContainer.addView(categoryCard);
            }
        }

    }
    private void LoadDanhMuc(String keyWord){
        danhMucContainer.removeAllViews();

        ArrayList<Category> categoryLists;
        categoryLists = HomeActivity.dao.findCategoryByName(keyWord);
        if (!categoryLists.isEmpty()){
            for (Category category: categoryLists) {
                CategoryCard categoryCard = new CategoryCard(requireContext(), category);
                categoryCard.setOnClickListener(v -> {
                    Intent intent = new Intent(requireContext(), FoodActivity.class);
                    intent.putExtra("categoryId", category.getId());
                    try {
                        startActivity(intent);
                    } catch (Exception e) {
                        Toast.makeText(getContext(), "Không thể hiển thị thông tin!", Toast.LENGTH_SHORT).show();
                    }

                });
                danhMucContainer.addView(categoryCard);
            }
        }

    }

    public void setupSearchBar() {
        // thanh tìm kiếm thông tin
        search_bar.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String s) {
                String nameCategory = search_bar.getQuery().toString();
                LoadDanhMuc(nameCategory);
                return false;
            }

            @Override
            public boolean onQueryTextChange(String s) {
                return false;
            }
        });
    }
}