package com.hugnh26n10ne.bestfoodapp.database;

import com.hugnh26n10ne.bestfoodapp.image.Photo;
import com.hugnh26n10ne.bestfoodapp.R;

import java.util.ArrayList;
import java.util.List;

public class DataInitFragmentHome {
    // list ảnh hiển thị trong home slider
    public static final List<Photo> listPhoto = new ArrayList<>();

    static {
        listPhoto.add(new Photo(R.drawable.bg_phobotai, "Phở bò tái", "4.9","(3k+ Rating)"));
        listPhoto.add(new Photo(R.drawable.bg_phobotai, "Phở bò Hà Nội", "4.3","(9k+ Rating)"));
    }
}
