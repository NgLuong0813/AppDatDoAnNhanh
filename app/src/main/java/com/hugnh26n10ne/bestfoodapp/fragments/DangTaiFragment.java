package com.hugnh26n10ne.bestfoodapp.fragments;

import android.content.Context;
import android.content.pm.PackageManager;
import android.Manifest;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.provider.MediaStore;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.Toast;

import com.hugnh26n10ne.bestfoodapp.HomeActivity;
import com.hugnh26n10ne.bestfoodapp.R;
import com.hugnh26n10ne.bestfoodapp.database.DatabaseHandler;
import com.hugnh26n10ne.bestfoodapp.model.Category;
import com.hugnh26n10ne.bestfoodapp.model.Food;
import com.hugnh26n10ne.bestfoodapp.model.Notify;
import com.hugnh26n10ne.bestfoodapp.model.NotifyToUser;

import org.jetbrains.annotations.Nullable;

import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

public class DangTaiFragment extends Fragment {

    private static final int PICK_IMAGE = 1; // Mã yêu cầu cho Intent
    private EditText edNameFood, edTypeNewFood, edIntroFood, edIngredientFood, edIntrumentsFood, edRecipeFood, edFinalFood;
    private Spinner sp_type;
    private Button btn_xacnhan, btn_upload, btn_tuchoi;
    private CheckBox cb_type;
    private ImageView image_upload;
    private String nameFood, introFood, ingredientFood, intrumentsFood, recipeFood, finalFood, type;
    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;

    public DangTaiFragment() {
        // Required empty public constructor
    }

    // TODO: Rename and change types and number of parameters
    public static DangTaiFragment newInstance(String param1, String param2) {
        DangTaiFragment fragment = new DangTaiFragment();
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
        View mainView = inflater.inflate(R.layout.fragment_dang_tai, container, false);
        UI(mainView);
        // Kiểm tra quyền truy cập
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            if (ContextCompat.checkSelfPermission(requireActivity(), Manifest.permission.READ_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(requireActivity(), new String[]{Manifest.permission.READ_EXTERNAL_STORAGE}, 1);
            }
        }
        btn_upload.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Gọi hàm upload ở đây
//                uploadFile();

                Intent intent = new Intent(Intent.ACTION_PICK);
                intent.setType("image/*");
                startActivityForResult(intent, PICK_IMAGE);

            }
        });

//        btn_tuchoi.setOnClickListener(v->{
//            Intent intent = new Intent(requireContext(), HomeActivity.class);
//            startActivity(intent);
//        });

        btn_xacnhan.setOnClickListener(v -> {
            nameFood = edNameFood.getText().toString();
            introFood = edIntroFood.getText().toString();
            ingredientFood = edIngredientFood.getText().toString();
            intrumentsFood = edIntrumentsFood.getText().toString();
            recipeFood = edRecipeFood.getText().toString();
            finalFood = edFinalFood.getText().toString();
            if (cb_type.isChecked()) {
                type = sp_type.getSelectedItem().toString();
            } else {
                type = edTypeNewFood.getText().toString();
            }
            if (image_upload == null) {
                Toast.makeText(requireContext(), "Vui lòng chọn ảnh", Toast.LENGTH_SHORT).show();
                return;
            }

            if (nameFood.isEmpty() || introFood.isEmpty() || ingredientFood.isEmpty() || recipeFood.isEmpty()) {
                Toast.makeText(requireContext(), "Vui lòng điền đầy đủ thông tin", Toast.LENGTH_SHORT).show();
            } else {
                try {
                    byte [] imageByte = DatabaseHandler.convertDrawableToByteArray(image_upload.getDrawable());
                    Food food = new Food(1, nameFood, imageByte, introFood, ingredientFood, intrumentsFood, recipeFood, finalFood);
                    boolean responFood = HomeActivity.dao.addFood(food);
                    boolean responCatefory = false;
                    if(!HomeActivity.dao.getBoleanCategoryByName(type)){
                        Category category = new Category(1, type, imageByte, type);
                        responCatefory = HomeActivity.dao.addCategory(category);
                    }
                    HomeActivity.dao.addFoodToCategory(HomeActivity.dao.getNewestFoodId(), HomeActivity.dao.getCategoryByName(type).getId());
                    Log.d("ErrorG", "loi food: "+ HomeActivity.dao.getCategoryByName(type).getId());
                    Log.d("ErrorG", "loi category: "+ responCatefory);

                    if (responFood) {
                        Toast.makeText(requireContext(), "Bạn đã đăng món ăn thành công!", Toast.LENGTH_SHORT).show();
                       // Make notify
                    HomeActivity.dao.addNotify(new Notify(1, "Món mới!",
                            "Bạn vừa đăng món mới!",
                            HomeActivity.dao.getDate()));
                    HomeActivity.dao.addNotifyToUser(new NotifyToUser(HomeActivity.dao.getNewestNotifyId(), HomeActivity.dao.getNewestUserId()));
                    HomeActivity.dao.addNotify(new Notify(1, "Món mới!",
                            "Bạn "+HomeActivity.user.getName()+" vừa đăng món mới!",
                            HomeActivity.dao.getDate()));

                        Intent intent = new Intent(requireContext(), HomeActivity.class);
                        startActivity(intent);

                        edNameFood.setText("");
                        edIntroFood.setText("");
                        edIngredientFood.setText("");
                        edIntrumentsFood.setText("");
                        edRecipeFood.setText("");
                        edFinalFood.setText("");


                    } else {
                        Toast.makeText(requireContext(), "Đăng món ăn thất bại!", Toast.LENGTH_SHORT).show();
                    }
                } catch (Exception e) {
                    Log.d("ErrorG", "loi : " + e);
                }

            }
        });
        return mainView;
    }

//    private void uploadFile() {
//        // URL của ảnh mà bạn muốn tải
//        // Mở Intent để chọn ảnh
//        Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
//        startActivityForResult(intent, PICK_IMAGE);
//    }
//
    @Override
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == PICK_IMAGE && resultCode == getActivity().RESULT_OK && data != null) {
            Uri selectedImage = data.getData();
            image_upload.setImageURI(selectedImage); // Hiển thị ảnh đã chọn
        }
    }

    public void UI(View view) {
        edNameFood = view.findViewById(R.id.edNameFood);
        edIntroFood = view.findViewById(R.id.edIntroFood);
        edIngredientFood = view.findViewById(R.id.edIngredientFood);
        edIntrumentsFood = view.findViewById(R.id.edIntrumentsFood);
        edRecipeFood = view.findViewById(R.id.edRecipeFood);
        edFinalFood = view.findViewById(R.id.edFinalFood);
        sp_type = view.findViewById(R.id.sp_type);
        btn_xacnhan = view.findViewById(R.id.btn_xacnhan);
        btn_upload = view.findViewById(R.id.btn_upload);
        btn_tuchoi = view.findViewById(R.id.btn_tuchoi);
        image_upload = view.findViewById(R.id.image_upload);
        cb_type = view.findViewById(R.id.cb_type);
        edTypeNewFood = view.findViewById(R.id.edTypeNewFood);

        ArrayList<Category> categoryArrayList = HomeActivity.dao.getCategoryList();
        ArrayAdapter<Category> categories = new ArrayAdapter<>(requireContext(), android.R.layout.simple_spinner_dropdown_item, categoryArrayList);
        sp_type.setAdapter(categories);

    }
}