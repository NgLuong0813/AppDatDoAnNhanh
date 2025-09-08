package com.hugnh26n10ne.bestfoodapp.fragments;

import android.graphics.Color;
import android.os.Bundle;

import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.hugnh26n10ne.bestfoodapp.HomeActivity;
import com.hugnh26n10ne.bestfoodapp.R;
import com.hugnh26n10ne.bestfoodapp.components.NotifyCard;
import com.hugnh26n10ne.bestfoodapp.model.Notify;

import java.util.ArrayList;

public class NotifyFragment extends Fragment {
    private LinearLayout notifyContainer;
    private LinearLayout btnNotifyApps, btnNotifyUser;
    private ImageView btn_back_notify;

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;

    public NotifyFragment() {
        // Required empty public constructor
    }


    // TODO: Rename and change types and number of parameters
    public static NotifyFragment newInstance(String param1, String param2) {
        NotifyFragment fragment = new NotifyFragment();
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
        View mainView = inflater.inflate(R.layout.fragment_notify, container, false);

        notifyContainer = mainView.findViewById(R.id.layout_notify);
        btnNotifyApps = mainView.findViewById(R.id.btn_notify_apps);
        TextView tvNotifyApps = mainView.findViewById(R.id.tv_notify_apps);
        btnNotifyUser = mainView.findViewById(R.id.btn_notify_user);
        TextView tvNotifyUser = mainView.findViewById(R.id.tv_notify_user);
        btn_back_notify = mainView.findViewById(R.id.btn_back_notify);
        btn_back_notify.setOnClickListener(view -> getActivity().finish());


        btnNotifyApps.setOnClickListener(view -> {
            btnNotifyApps.setBackground(ContextCompat.getDrawable(requireContext(), R.color.silver));
            tvNotifyApps.setTextColor(Color.WHITE);
            btnNotifyUser.setBackground(ContextCompat.getDrawable(requireContext(), R.color.white));
            tvNotifyUser.setTextColor(Color.BLACK);

            LoadNotify("apps");
        });

        btnNotifyUser.setOnClickListener(view -> {
            btnNotifyApps.setBackground(ContextCompat.getDrawable(requireContext(), R.color.white));
            tvNotifyApps.setTextColor(Color.BLACK);
            btnNotifyUser.setBackground(ContextCompat.getDrawable(requireContext(), R.color.silver));
            tvNotifyUser.setTextColor(Color.WHITE);

            LoadNotify("user");
        });

        LoadNotify("apps");

        return mainView;
    }

    private void LoadNotify(String type) {
        // xóa tất cả thông báo trước đó
        notifyContainer.removeAllViews();

        ArrayList<Notify> listNotify;
        if (type.equals("apps")) {
            listNotify = HomeActivity.dao.getSystemNotify();
        } else {
            listNotify = HomeActivity.dao.getUserNotify(HomeActivity.user.getId());
        }

        for (Notify notify : listNotify) {
            notifyContainer.addView(new NotifyCard(requireContext(), notify,type));
        }
    }
}