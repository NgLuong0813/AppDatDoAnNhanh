package com.hugnh26n10ne.bestfoodapp.fragments;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.SearchView;
import android.widget.TextView;
import android.widget.Toast;

import com.hugnh26n10ne.bestfoodapp.HomeActivity;
import com.hugnh26n10ne.bestfoodapp.R;
import com.hugnh26n10ne.bestfoodapp.activity.FoodActivity;
import com.hugnh26n10ne.bestfoodapp.adapters.FoodAdapter;
import com.hugnh26n10ne.bestfoodapp.database.DAO;
import com.hugnh26n10ne.bestfoodapp.database.DataInitFragmentHome;
import com.hugnh26n10ne.bestfoodapp.database.DatabaseHandler;
import com.hugnh26n10ne.bestfoodapp.image.Photo;
import com.hugnh26n10ne.bestfoodapp.image.PhotoAdapter;
import com.hugnh26n10ne.bestfoodapp.model.Food;
import com.hugnh26n10ne.bestfoodapp.model.FoodSaved;
import com.hugnh26n10ne.bestfoodapp.model.User;

import java.util.ArrayList;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

import me.relex.circleindicator.CircleIndicator;

public class HomeFragment extends Fragment {

    private Intent intent;
    private View mainView;
    private LinearLayout layout_container;
    private DAO dao;
    public static User user;

    private ViewPager viewPager;
    private List<Photo> listPhoto; // danh sách các ảnh để hiển thị
    private Timer timer; // thằng này sẽ sét thời gian các ảnh hiển thị
    private ImageView imageProfile, imageNotify;
    private TextView tvNameProfile , tv_ViewAllFoodNew, tv_ViewAllFoodPopular;
    private SearchView search_bar;

    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    private String mParam1;
    private String mParam2;

    public HomeFragment() {

    }

    public static HomeFragment newInstance(String param1, String param2) {
        HomeFragment fragment = new HomeFragment();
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


    @SuppressLint("SetTextI18n")
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.fragment_home, container, false);




        tv_ViewAllFoodNew = rootView.findViewById(R.id.tv_ViewAllFoodNew);
        tv_ViewAllFoodNew.setOnClickListener(v -> {
            Intent intent = new Intent(requireContext(), FoodActivity.class);
            intent.putExtra("foodRequest", "allFood");
            startActivity(intent);

        });

        // đẩy dữ liệu vào User
        imageProfile = rootView.findViewById(R.id.image_profile);
        imageProfile.setImageBitmap(DatabaseHandler.convertByteArrayToBitmap(user.getImage()));

        imageProfile.setOnClickListener(v -> {
            Intent intent = new Intent(requireContext(), HomeActivity.class);
            intent.putExtra("request", "caNhan");
            startActivity(intent);
        });

        imageNotify = rootView.findViewById(R.id.image_notify);
        imageNotify.setOnClickListener(v -> {
            Intent intent = new Intent(requireContext(), HomeActivity.class);
            intent.putExtra("request", "notify");
            startActivity(intent);
        });

        tvNameProfile = rootView.findViewById(R.id.tvNameProfile);
        tvNameProfile.setText("Chào " + user.getName() + ",");

        // Khởi tạo ViewPager và PhotoAdapter
        viewPager = rootView.findViewById(R.id.viewPager);
        CircleIndicator circleIndicator = rootView.findViewById(R.id.circle_indicator);

        listPhoto = DataInitFragmentHome.listPhoto;
        PhotoAdapter photoAdapter = new PhotoAdapter(requireContext(), listPhoto);
        viewPager.setAdapter(photoAdapter);

        circleIndicator.setViewPager(viewPager);
        photoAdapter.registerDataSetObserver(circleIndicator.getDataSetObserver());
        autoSildeImage(); // thiết lập thời gian hiển thị ảnh


        // Khởi tạo RecyclerView và hiển thị danh sách Món ăn mới
        RecyclerView recyclerView = rootView.findViewById(R.id.recyclerView_NewFood);

        GridLayoutManager gridLayoutManager = new GridLayoutManager(requireContext(), 2);
        FoodAdapter foodAdapter = new FoodAdapter(requireContext(), HomeActivity.dao.getFoodLists());
        recyclerView.setLayoutManager(gridLayoutManager);
        recyclerView.setAdapter(foodAdapter);

        // Trả về rootView sau khi đã cài đặt RecyclerView
        return rootView;
    }


    // thiết lập thời gian lặp lại ảnh
    private void autoSildeImage() {
        if (listPhoto == null || listPhoto.isEmpty() || viewPager == null) return;

        // init timer
        if (timer == null) timer = new Timer();
        timer.schedule((new TimerTask() {
            @Override
            public void run() {
                new Handler(Looper.getMainLooper()).post(() -> {
                    int currentItem = viewPager.getCurrentItem();
                    int totalItem = listPhoto.size() - 1;
                    if (currentItem < totalItem) {
                        currentItem++;
                        viewPager.setCurrentItem(currentItem);
                    } else {
                        viewPager.setCurrentItem(0);
                    }
                });
            }
        }), 500, 3000);
    }


    // hủy thằng timer đi, nếu fragment không tồn tại nữa
    @Override
    public void onDestroy() {
        super.onDestroy();
        if (timer != null) {
            timer.cancel();
            timer = null;
        }
    }

    @Override
    public void onResume() {
        super.onResume();
    }

}