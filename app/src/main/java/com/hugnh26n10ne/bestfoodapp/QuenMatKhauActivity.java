package com.hugnh26n10ne.bestfoodapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;


import androidx.appcompat.app.AppCompatActivity;

import com.hugnh26n10ne.bestfoodapp.callAPI.ApiClient;
import com.hugnh26n10ne.bestfoodapp.callAPI.ApiService;

import java.util.regex.Matcher;
import java.util.regex.Pattern;


import retrofit2.Callback;
import retrofit2.Call;
import retrofit2.Response;


public class QuenMatKhauActivity extends AppCompatActivity {
    private Button btnSend;
    private EditText edtEmail;
    ApiService apiService = ApiClient.getApiService();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.layout_quen_mat_khau);
        btnSend = findViewById(R.id.btnSend);
        btnSend.setOnClickListener(v-> {
            String emailOrPhone = HomeActivity.user.getEmail();
            if(!emailOrPhone.isEmpty()){
                if (isValidEmail(emailOrPhone)) {
                    // Tạo yêu cầu đặt lại mật khẩu bằng Retrofit hoặc OkHttp
                    apiService.requestPasswordReset(emailOrPhone).enqueue(new Callback<Void>() {
                        public void onResponse(Call<Void> call, Response<Void> response) {
                            if (response.isSuccessful()) {
                                Toast.makeText(QuenMatKhauActivity.this, "Đã gửi email khôi phục!", Toast.LENGTH_SHORT).show();
                            } else {
                                Toast.makeText(QuenMatKhauActivity.this, "Lỗi. Vui lòng thử lại!", Toast.LENGTH_SHORT).show();
                            }
                        }

                        public void onFailure(Call<Void> call, Throwable t) {
                            Toast.makeText(QuenMatKhauActivity.this, "Lỗi kết nối!", Toast.LENGTH_SHORT).show();
                        }
                    });
                } else {
                    Toast.makeText(this, "Email không hợp lệ", Toast.LENGTH_SHORT).show();
                }
            }else{
                emailOrPhone = HomeActivity.user.getNumberPhone();
            }

        });




    }
    public static boolean isValidEmail(String email) {
        // Biểu thức chính quy cho định dạng email
        String emailRegex = "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@" +
                "[a-zA-Z0-9-]+(\\.[a-zA-Z0-9-]+)*" +
                "\\.[a-zA-Z]{2,7}$";
        Pattern pattern = Pattern.compile(emailRegex);
        Matcher matcher = pattern.matcher(email);
        return matcher.matches();
    }

}