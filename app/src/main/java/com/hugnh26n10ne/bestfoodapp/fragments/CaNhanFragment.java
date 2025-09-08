package com.hugnh26n10ne.bestfoodapp.fragments;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.hugnh26n10ne.bestfoodapp.DangNhapActivity;
import com.hugnh26n10ne.bestfoodapp.HomeActivity;
import com.hugnh26n10ne.bestfoodapp.PolicyActivity;
import com.hugnh26n10ne.bestfoodapp.R;
import com.hugnh26n10ne.bestfoodapp.UserInformationActivity;
import com.hugnh26n10ne.bestfoodapp.database.DatabaseHandler;

public class CaNhanFragment extends Fragment {

    private View mainView;
    private Intent intent;

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;

    public CaNhanFragment() {
        // Required empty public constructor
    }

    // TODO: Rename and change types and number of parameters
    public static CaNhanFragment newInstance(String param1, String param2) {
        CaNhanFragment fragment = new CaNhanFragment();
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
        mainView = inflater.inflate(R.layout.fragment_ca_nhan, container, false);
        referenceComponent();
        return mainView;
    }

    private void referenceComponent() {
        LinearLayout user_information = mainView.findViewById(R.id.layout_user_information);
        user_information.setOnClickListener(view -> {
                    intent = new Intent(getContext(), UserInformationActivity.class);
                    startActivity(intent);

                }
        );

        LinearLayout btn_information = mainView.findViewById(R.id.btn_information_layout);
        btn_information.setOnClickListener(view -> {
                    intent = new Intent(getContext(), UserInformationActivity.class);
                    startActivity(intent);
                }
        );
        LinearLayout saved_food = mainView.findViewById(R.id.account_btn_layout_saved_food);
        saved_food.setOnClickListener(view -> {
            intent = new Intent(getActivity(), HomeActivity.class);
            intent.putExtra("request", "saved_food");
            startActivity(intent);
        });

        LinearLayout notify = mainView.findViewById(R.id.account_btn_layout_notify);
        notify.setOnClickListener(view -> {
            intent = new Intent(getActivity(), HomeActivity.class);
            intent.putExtra("request", "notify");
            startActivity(intent);
        });

        LinearLayout policy = mainView.findViewById(R.id.account_btn_layout_policy);
        policy.setOnClickListener(view -> {
            intent = new Intent(getContext(), PolicyActivity.class);
            startActivity(intent);
        });

        LinearLayout logout = mainView.findViewById(R.id.account_btn_layout_logout);
        logout.setOnClickListener(view -> {
            AlertDialog.Builder dialog = new AlertDialog.Builder(getContext());
            dialog.setMessage("Bạn có muốn đăng xuất tài khoản ?");
            dialog.setPositiveButton("Có", (dialogInterface, i) -> {
                Toast.makeText(requireContext(), "Đã đăng xuất khỏi hệ thống!", Toast.LENGTH_SHORT).show();
                requireActivity().finish();
                startActivity(new Intent(getActivity(), DangNhapActivity.class));
            });
            dialog.setNegativeButton("Không", (dialogInterface, i) -> {
            });
            dialog.show();
        });

        TextView txtUser_name = mainView.findViewById(R.id.account_user_name);
        txtUser_name.setText(HomeActivity.user.getName());
        ImageView image_Profile = mainView.findViewById(R.id.image_profile);
        image_Profile.setImageBitmap(DatabaseHandler.convertByteArrayToBitmap(HomeActivity.user.getImage()));
    }
}