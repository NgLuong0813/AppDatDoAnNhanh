package com.hugnh26n10ne.bestfoodapp;

import android.annotation.SuppressLint;
import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.hugnh26n10ne.bestfoodapp.R;
import com.hugnh26n10ne.bestfoodapp.database.DAO;
import com.hugnh26n10ne.bestfoodapp.database.DatabaseHandler;
import com.hugnh26n10ne.bestfoodapp.fragments.CaNhanFragment;
import com.hugnh26n10ne.bestfoodapp.model.Notify;
import com.hugnh26n10ne.bestfoodapp.model.NotifyToUser;
import com.hugnh26n10ne.bestfoodapp.model.User;

import java.text.SimpleDateFormat;
import java.util.Calendar;

public class UserInformationActivity extends AppCompatActivity implements AdapterView.OnItemSelectedListener{
    private EditText edUser_name, edUser_email,edUser_phone, edUser_DoB, edUser_password;
    private Spinner spUser_gender;
    private Calendar calendar;
    private String newUser_name, newUser_email,newUser_phone, newUser_DoB, newUser_gender, newUser_password;
    private DAO dao;
    private ImageView image_user;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.layout_user_information);

        dao = new DAO(this);
        UI();
        SetUI();

    }
    private void UI(){
        edUser_name = findViewById(R.id.editText_user_name);
        edUser_email = findViewById(R.id.editText_user_email);
        edUser_phone = findViewById(R.id.editText_user_phone);
        edUser_DoB = findViewById(R.id.user_birthday_pick);
        edUser_DoB.setOnClickListener(view -> PickDate());
        edUser_password = findViewById(R.id.editText_user_password);
        image_user = findViewById(R.id.image_user);

        spUser_gender = findViewById(R.id.spinner_user_gender);
        ArrayAdapter<CharSequence> genders = ArrayAdapter.createFromResource(this, R.array.gioitinh, androidx.appcompat.R.layout.support_simple_spinner_dropdown_item);
        genders.setDropDownViewResource(androidx.appcompat.R.layout.support_simple_spinner_dropdown_item);
        spUser_gender.setAdapter(genders);
        spUser_gender.setOnItemSelectedListener( this);

        Button btnChange = findViewById(R.id.btnChangeUserInformation);
        btnChange.setOnClickListener(view -> {
            newUser_name = edUser_name.getText().toString().trim();
            newUser_gender = spUser_gender.getSelectedItem().toString();
            newUser_email = edUser_email.getText().toString().trim();
            newUser_phone = edUser_phone.getText().toString().trim();
            newUser_DoB = edUser_DoB.getText().toString();
            newUser_password = edUser_password.getText().toString();

            if(newUser_name.isEmpty() || newUser_phone.isEmpty() || newUser_DoB.isEmpty() || newUser_password.isEmpty()||newUser_email.isEmpty()){
                Toast.makeText(this, "Vui lòng điền đầy đủ thông tin", Toast.LENGTH_SHORT).show();
            } else {
                String oldPassword = HomeActivity.user.getPassword();
                User editUser = new User(HomeActivity.user.getId(),
                        newUser_name, newUser_gender, newUser_DoB, newUser_phone,newUser_email,
                        HomeActivity.user.getUsername(),
                        newUser_password, HomeActivity.user.getImage() ,HomeActivity.user.getRole());
                dao.updateUser(editUser);
                if(!oldPassword.equals(newUser_password)){
                    Toast.makeText(this, "Vui lòng đăng nhập lại", Toast.LENGTH_SHORT).show();
                     //Make notify
                    dao.addNotify(new Notify(1, "Mật khẩu thay đổi!",
                            "Vui lòng đăng nhập lại để cập nhật thông tin!",
                            dao.getDate()));
                    dao.addNotifyToUser(new NotifyToUser(dao.getNewestNotifyId(), dao.getNewestUserId()));
                } else {
                    Toast.makeText(this, "Thay đổi thông tin thành công", Toast.LENGTH_SHORT).show();
                }
                HomeActivity.user = editUser;
                finish();

            }
        });
        Button btnCancel = findViewById(R.id.btnCancelChangeUserInformation);
        btnCancel.setOnClickListener(view -> finish());
    }
    private void SetUI(){
        edUser_name.setText(HomeActivity.user.getName());
        edUser_email.setText(HomeActivity.user.getEmail());
        edUser_phone.setText(HomeActivity.user.getNumberPhone());
        edUser_DoB.setText(HomeActivity.user.getDate_of_birth());
        edUser_password.setText(HomeActivity.user.getPassword());

        switch (HomeActivity.user.getGender()){
            case "Nam":
                spUser_gender.setSelection(0);
                break;
            case "Nữ":
                spUser_gender.setSelection(1);
                break;
            default:
                spUser_gender.setSelection(2);
                break;

        }

        image_user.setImageBitmap(DatabaseHandler.convertByteArrayToBitmap(HomeActivity.user.getImage()));


    }
    private void PickDate(){
        calendar = Calendar.getInstance();
        DatePickerDialog dialog = new DatePickerDialog(this, (datePicker, year, month, day) -> {
            calendar.set(year, month, day);
            @SuppressLint("SimpleDateFormat")
            SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
            edUser_DoB.setText(dateFormat.format(calendar.getTime()));
        }, calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH));
        dialog.show();
    }
    public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
        spUser_gender.setTextAlignment(i);
    }

    public void onNothingSelected(AdapterView<?> adapterView) {
        spUser_gender.setTransitionName(HomeActivity.user.getGender());
    }
}