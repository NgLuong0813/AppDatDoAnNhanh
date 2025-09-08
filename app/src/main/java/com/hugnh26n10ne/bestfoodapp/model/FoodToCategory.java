package com.hugnh26n10ne.bestfoodapp.model;

public class FoodToCategory {
    private Integer foodId;
    private Integer categoryId;

    public FoodToCategory() {
    }

    public FoodToCategory(Integer foodId, Integer categoryId) {
        this.foodId = foodId;
        this.categoryId = categoryId;
    }

    public Integer getFoodId() {
        return foodId;
    }

    public void setFoodId(Integer foodId) {
        this.foodId = foodId;
    }

    public Integer getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Integer categoryId) {
        this.categoryId = categoryId;
    }
}
