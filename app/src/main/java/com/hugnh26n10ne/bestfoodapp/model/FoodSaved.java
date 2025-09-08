package com.hugnh26n10ne.bestfoodapp.model;

public class FoodSaved {
    private Integer id_food;
    private Integer id_user;

    public FoodSaved() {
    }

    public FoodSaved(Integer id_food, Integer id_user) {
        this.id_food = id_food;
        this.id_user = id_user;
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
}
