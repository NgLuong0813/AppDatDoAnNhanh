package com.hugnh26n10ne.bestfoodapp;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputType;
import android.text.TextWatcher;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.hugnh26n10ne.bestfoodapp.database.DAO;
import com.hugnh26n10ne.bestfoodapp.database.DatabaseHandler;
import com.hugnh26n10ne.bestfoodapp.databinding.LayoutDangnhapBinding;
import com.hugnh26n10ne.bestfoodapp.fragments.HomeFragment;
import com.hugnh26n10ne.bestfoodapp.model.User;

public class DangNhapActivity extends AppCompatActivity {

    LayoutDangnhapBinding binding;
    public static DAO dao;
    private SharedPreferences sharedPreferences;
    public static final String PREFERENCES = "blog_info";
    private boolean isPasswordVisible = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = LayoutDangnhapBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

//        init();
        dao = new DAO(this);
        checkLogin();

        sharedPreferences = getSharedPreferences(PREFERENCES, Context.MODE_PRIVATE);
        binding.edtUsername.setText(sharedPreferences.getString("username", ""));
        binding.edtPassword.setText(sharedPreferences.getString("password", ""));

        binding.btnShow.setOnClickListener(v -> togglePasswordVIsibility());


        DangKiForm();
    }

    private void init() {

    }

    @SuppressLint("SetTextI18n")
    private void checkLogin() {
        binding.btnDangNhap.setOnClickListener(view -> {
            String username = binding.edtUsername.getText().toString().trim();
            String password = binding.edtPassword.getText().toString().trim();

            User userExists = dao.getUserByUsernameAndPassword(username, password);

            if (!username.isEmpty() && !password.isEmpty()) {
                boolean isRightAuthentication = false;
                if (userExists != null) {
                    isRightAuthentication = dao.signIn(userExists);

                }
                if (isRightAuthentication) { // Đăng nhập thành công
                    if(binding.cbxNhoMatKhau.isChecked()){
                        SharedPreferences.Editor editor = sharedPreferences.edit();
                        editor.putString("username", userExists.getUsername());
                        editor.putString("password", userExists.getPassword());
                        editor.apply();
                    }else{
                        SharedPreferences.Editor editor = sharedPreferences.edit();
                        editor.putString("username", "");
                        editor.putString("password", "");
                        editor.apply();
                    }

                    Intent intent = new Intent(DangNhapActivity.this, HomeActivity.class);
                    HomeActivity.user = userExists;//Truyền tài khoản sang HomeActivity
                    HomeFragment.user = userExists;
                    startActivity(intent);// chuyển sang home
                } else { // Đăng nhập thất bại
                    if (!dao.checkUsername(username)) {
                        Toast.makeText(getApplicationContext(), "Tài khoản không đúng!", Toast.LENGTH_SHORT).show();
                    } else if (!dao.checkPasswordToCurrentUsername(username, password)) {
                        Toast.makeText(getApplicationContext(), "Mật khẩu không đúng!", Toast.LENGTH_SHORT).show();
                    }
                    Toast.makeText(getApplicationContext(), "Đăng nhập thất bại!", Toast.LENGTH_SHORT).show();
                }
            } else {
                Toast.makeText(getApplicationContext(), "Vui lòng nhập đầy đủ thông tin!", Toast.LENGTH_SHORT).show();
                return;
            }

        });




        binding.edtUsername.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void afterTextChanged(Editable editable) {
//                if (!isPasswordVisible) {
//                    binding.edtPassword.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);  // Nếu mật khẩu đang ẩn, đặt lại InputType để ẩn mật khẩu
//                    binding.edtPassword.setSelection(binding.edtPassword.getText().length());  // Di chuyển con trỏ đến cuối văn bản để tránh việc mất vị trí khi thay đổi InputType
//                }
            }
        });

    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (data != null) {
            binding.edtUsername.setText(data.getStringExtra("username"));
            binding.edtUsername.setText(data.getStringExtra("password"));
        }
    }
    // hiện password
    private void togglePasswordVIsibility() {
        isPasswordVisible = !isPasswordVisible;
        binding.btnShow.setBackgroundResource(isPasswordVisible ? R.drawable.hide : R.drawable.show);
        int inputType = isPasswordVisible ? (InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD) :
                (InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);
        binding.edtPassword.setInputType(inputType);
        // để con trỏ xuống dưới
        binding.edtPassword.setSelection(binding.edtPassword.getText().length());
    }

    private void DangKiForm() {
        binding.dangKiQuaText.setOnClickListener(v -> {
            Intent intent = new Intent(getApplicationContext(), DangKyActivity.class);
            startActivityForResult(intent, 0);
        });
    }
}