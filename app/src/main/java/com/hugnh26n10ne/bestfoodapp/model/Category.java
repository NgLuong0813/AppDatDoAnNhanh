package com.hugnh26n10ne.bestfoodapp.model;

import androidx.annotation.NonNull;

public class Category {
    private Integer id;
    private String name;
    private byte[] image;
    private String description;

    public Category() {
    }

    public Category(Integer id, String name, byte[] image, String description) {
        this.id = id;
        this.name = name;
        this.image = image;
        this.description = description;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public byte[] getImage() {
        return image;
    }

    public void setImage(byte[] image) {
        this.image = image;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    // Ghi đè phương thức toString
    @NonNull
    @Override
    public String toString() {
        return name; // Trả về tên danh mục
    }
}
