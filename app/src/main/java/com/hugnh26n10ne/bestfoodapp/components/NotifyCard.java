package com.hugnh26n10ne.bestfoodapp.components;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.hugnh26n10ne.bestfoodapp.HomeActivity;
import com.hugnh26n10ne.bestfoodapp.R;
import com.hugnh26n10ne.bestfoodapp.database.DatabaseHandler;
import com.hugnh26n10ne.bestfoodapp.model.Notify;

import java.util.Objects;

public class NotifyCard extends LinearLayout implements BaseComponent  {
    TextView tvTitle, tvContent, tvDateMake;
    Notify notify;
    ImageView image_notify;
    public NotifyCard(Context context) {
        super(context);
    }

    public NotifyCard(Context context, Notify notify, String typeNotify) {
        super(context);
        this.notify = notify;


        initControl(context,typeNotify);
    }
    @Override
    public void initUI() {
        tvTitle = findViewById(R.id.tvTitleNotify);
        tvContent = findViewById(R.id.tvContentNotify);
        tvDateMake = findViewById(R.id.tvDateMakeNotify);
        image_notify = findViewById(R.id.image_notify);
    }

    @Override
    public void initControl(Context context) {

    }

    public void initControl(Context context, String typeNotify){
        LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        inflater.inflate(R.layout.notify_card_item, this);

        initUI();

        //Set text
        if(typeNotify.equals("apps")){
            image_notify.setImageResource(R.drawable.logo);
        }else{
            image_notify.setImageBitmap(DatabaseHandler.convertByteArrayToBitmap(HomeActivity.user.getImage()));
        }
        tvTitle.setText(notify.getTitle());
        tvContent.setText(notify.getContent());
        tvDateMake.setText(notify.getDate_make());
    }
}