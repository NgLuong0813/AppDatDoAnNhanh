package com.hugnh26n10ne.bestfoodapp.model;

public class FoodShare {
    private Integer id_food;
    private Integer id_user;
    private String date_make;

    public FoodShare() {
    }

    public FoodShare(Integer id_food, Integer id_user, String date_make) {
        this.id_food = id_food;
        this.id_user = id_user;
        this.date_make = date_make;
    }

    public Integer getId_food() {
        return id_food;
    }

    public void setId_food(Integer id_food) {
        this.id_food = id_food;
    }

    public Integer getId_user() {
        return id_user;
    }

    public void setId_user(Integer id_user) {
        this.id_user = id_user;
    }

    public String getDate_make() {
        return date_make;
    }

    public void setDate_make(String date_make) {
        this.date_make = date_make;
    }
}
