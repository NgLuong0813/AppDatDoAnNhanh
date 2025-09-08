package com.hugnh26n10ne.bestfoodapp;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.MenuItem;


import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationBarView;
import com.hugnh26n10ne.bestfoodapp.database.DAO;
import com.hugnh26n10ne.bestfoodapp.databinding.LayoutHomeBinding;
import com.hugnh26n10ne.bestfoodapp.fragments.CaNhanFragment;
import com.hugnh26n10ne.bestfoodapp.fragments.DangTaiFragment;
import com.hugnh26n10ne.bestfoodapp.fragments.DanhMucFragment;
import com.hugnh26n10ne.bestfoodapp.fragments.HomeFragment;
import com.hugnh26n10ne.bestfoodapp.fragments.NotifyFragment;
import com.hugnh26n10ne.bestfoodapp.fragments.YeuThichFragment;
import com.hugnh26n10ne.bestfoodapp.model.User;

public class HomeActivity extends AppCompatActivity {
    public static User user;
    public static DAO dao;
    private Fragment homeFragment, yeuThichFragment, danhMucFragment, caNhanFragment, notifyFragment, dangTaiFragment;
    private FragmentManager fragmentManager;
    public BottomNavigationView bottomNavigationView;
    LayoutHomeBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = LayoutHomeBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        Integer userID = user.getId(); // dữ liệu user đã được truyền vào ở phần đăng nhập tài khoản rồi
        FoodDetailActivity.userID = userID; // truyền userID của người dùng qua FoodDetailsActivity

        dao = new DAO(this);

        initializeUI();
        clickButtonNavigation();

        Intent intent = getIntent();
        String request = intent.getStringExtra("request");

        if (request != null) {
            switch (request) {
                case "home":
                    replaceFragment(homeFragment, 0);
                    break;
                case "yeuThich":
                case "saved_food":
                    replaceFragment(yeuThichFragment, 1);
                    break;
                case "danhMuc":
                    replaceFragment(danhMucFragment, 2);
                    break;
                case "caNhan":
                    replaceFragment(caNhanFragment, 3);
                    break;
                case "notify":
                    replaceFragment(notifyFragment, 4);
                    break;

                default:
                    replaceFragment(homeFragment, 0);
                    break;
            }
        } else {
            replaceFragment(homeFragment, 0);
        }


    }

    public void initializeUI() {
        homeFragment = new HomeFragment();
        dangTaiFragment = new DangTaiFragment();
        yeuThichFragment = new YeuThichFragment();
        danhMucFragment = new DanhMucFragment();
        caNhanFragment = new CaNhanFragment();
        notifyFragment = new NotifyFragment();
        bottomNavigationView = findViewById(R.id.bottomNavigationView);
        fragmentManager = getSupportFragmentManager();
    }


    public void clickButtonNavigation() {
        loadFragment(homeFragment);

        // Ẩn hoặc hiện item dang tai dựa trên vai trò
        if (user.getRole() == 1) {
            bottomNavigationView.getMenu().findItem(R.id.dangTaiFragment).setVisible(true);
        } else {
            bottomNavigationView.getMenu().findItem(R.id.dangTaiFragment).setVisible(false);
        }

        binding.bottomNavigationView.setOnItemSelectedListener(new NavigationBarView.OnItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                if (item.getItemId() == R.id.homeFragment) {
                    loadFragment(homeFragment);
                } else if (item.getItemId() == R.id.yeuThichFragment) {
                    loadFragment(yeuThichFragment);
                } else if (item.getItemId() == R.id.danhMucFragment) {
                    loadFragment(danhMucFragment);
                } else if (item.getItemId() == R.id.caNhanFragment) {
                    loadFragment(caNhanFragment);
                }else if (item.getItemId() == R.id.dangTaiFragment) {
                    if(user.getRole() == 1){
                        loadFragment(dangTaiFragment);
                    }
                } else {
                    return true;
                }
                return true;
            }
        });
    }

    private void loadFragment(Fragment fragment) {
        fragmentManager
                .beginTransaction()
                .replace(R.id.fragmentContainerView, fragment)
                .commit();
    }

    private void replaceFragment(Fragment fragment, int indexItem) {
        FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
        transaction.replace(R.id.fragmentContainerView, fragment);
        transaction.setTransition(FragmentTransaction.TRANSIT_NONE);
        transaction.commit();
    }
}