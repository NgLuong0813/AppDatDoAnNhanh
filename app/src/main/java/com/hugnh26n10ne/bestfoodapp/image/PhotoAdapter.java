package com.hugnh26n10ne.bestfoodapp.image;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.viewpager.widget.PagerAdapter;

import com.bumptech.glide.Glide;
import com.hugnh26n10ne.bestfoodapp.R;

import java.util.List;

public class PhotoAdapter extends PagerAdapter {
    private final Context context;
    private final List<Photo> listPhoto;

    public PhotoAdapter(Context context, List<Photo> listPhoto) {
        this.context = context;
        this.listPhoto = listPhoto;
    }

    @NonNull
    @Override
    public Object instantiateItem(@NonNull ViewGroup container, int position) {
        View view = LayoutInflater
                .from(container.getContext())
                .inflate(R.layout.photo_slider_item, container, false);

        ImageView imagePhoto = view.findViewById(R.id.image_photo);
        TextView title = view.findViewById(R.id.textViewNameFood);
        TextView rating = view.findViewById(R.id.tvRating);
        Photo photo = listPhoto.get(position);
        if (photo != null) {
            Glide.with(context)
                    .load(photo.getResourceId())
                    .into(imagePhoto);

            // Gán dữ liệu cho TextView title và rating
            title.setText(photo.getTitle());  // Giả sử photo có phương thức getTitle()
            rating.setText(String.valueOf(photo.getRating() +" "+ photo.getRatingPoint()));  // Giả sử photo có phương thức getRating()
        }

        // add view to viewgroup
        container.addView(view);

        return view;
    }

    @Override
    public int getCount() {
        return (listPhoto != null) ? listPhoto.size() : 0;
    }

    @Override
    public boolean isViewFromObject(@NonNull View view, @NonNull Object object) {
        return view == object;
    }

    @Override
    public void destroyItem(@NonNull ViewGroup container, int position, @NonNull Object object) {
        container.removeView((View) object);
    }
}
