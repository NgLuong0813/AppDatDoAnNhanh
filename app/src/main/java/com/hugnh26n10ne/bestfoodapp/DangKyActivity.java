package com.hugnh26n10ne.bestfoodapp;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputType;
import android.text.TextWatcher;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.res.ResourcesCompat;

import com.hugnh26n10ne.bestfoodapp.R;
import com.hugnh26n10ne.bestfoodapp.database.DAO;
import com.hugnh26n10ne.bestfoodapp.database.DatabaseHandler;
import com.hugnh26n10ne.bestfoodapp.databinding.LayoutDangkyBinding;
import com.hugnh26n10ne.bestfoodapp.model.Notify;
import com.hugnh26n10ne.bestfoodapp.model.NotifyToUser;
import com.hugnh26n10ne.bestfoodapp.model.User;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class DangKyActivity extends AppCompatActivity {

    LayoutDangkyBinding binding;
    public DAO dao;
    private boolean isPasswordVisible = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = LayoutDangkyBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        dao = new DAO(this);
        init();
        referenceSignUpAccount();

        binding.btnShow.setOnClickListener(v -> togglePasswordVIsibility());

        DangNhapForm();

    }

    private void init() {

    }

    @SuppressLint("SetTextI18n")
    private void referenceSignUpAccount() {
        binding.btnDangKi.setOnClickListener(v -> {
            String username = binding.edtUsername.getText().toString();
            String password = binding.edtPassword.getText().toString();
            String confirmPassword = binding.edtRePassword.getText().toString();

            if (username.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
                Toast.makeText(getApplicationContext(), "Vui lòng nhập đầy đủ thông tin", Toast.LENGTH_SHORT).show();

                return;
            }
            if (!confirmPassword.equals(password)) {
                Toast.makeText(getApplicationContext(), "Mật khẩu không trùng khớp", Toast.LENGTH_SHORT).show();
                return;
            }
            if (dao.UserExited(username)) {
                Toast.makeText(getApplicationContext(), "Tài khoản đã tồn tại", Toast.LENGTH_SHORT).show();
            } else if (!dao.UserExited(username) && binding.edtUsername.length() >= 8 && binding.edtPassword.length() >= 6) {
                dao.addUser(new User(null, "", "", "", "", "", username, password, DatabaseHandler.convertDrawableToByteArray(ResourcesCompat.getDrawable(getApplicationContext().getResources(), R.drawable.profile,null)), 0));
                Toast.makeText(getApplicationContext(), "Đăng ký thành công", Toast.LENGTH_SHORT).show();

                // Tạo notify
                dao.addNotify(new Notify(1, "Đăng ký thành công tài khoản", "Chúc mừng bạn đã đăng kí thành công tài khoản! Hãy cập nhật thông tin cá nhân để có trải nghiệm tốt hơn!", LocalDate.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy"))));
                dao.addNotifyToUser(new NotifyToUser(dao.getNewestNotifyId(), dao.getNewestUserId()));

                // Quay lại đăng nhập
                Intent intent = new Intent();
                intent.putExtra("username", username);
                intent.putExtra("password", password);
                setResult(0, intent);

                //finish();
                startActivity(new Intent(getApplicationContext(), DangNhapActivity.class));

            }

        });

        // Hiện password



        binding.edtUsername.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void afterTextChanged(Editable editable) {
                if (binding.edtUsername.length() < 8) {
                    Toast.makeText(getApplicationContext(), "Vui lòng nhập ít nhất 8 ký tự", Toast.LENGTH_SHORT).show();
                }
            }
        });

        binding.edtPassword.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void afterTextChanged(Editable editable) {
                if(binding.edtPassword.length() < 6){
                    Toast.makeText(getApplicationContext(), "Vui lòng nhập ít nhất 6 ký tự", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
    // hiện password
    private void togglePasswordVIsibility() {
        isPasswordVisible = !isPasswordVisible;
        binding.btnShow.setBackgroundResource(isPasswordVisible ? R.drawable.hide : R.drawable.show);
        int inputType = isPasswordVisible ? (InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD) :
                (InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);
        binding.edtPassword.setInputType(inputType);
        binding.edtRePassword.setInputType(inputType);
        // để con trỏ xuống dưới
        binding.edtPassword.setSelection(binding.edtPassword.getText().length());
        binding.edtRePassword.setSelection(binding.edtRePassword.getText().length());
    }


    private void DangNhapForm() {
        binding.dangNhapQuaText.setOnClickListener(view -> startActivity(new Intent(this, DangNhapActivity.class)));
    }


}