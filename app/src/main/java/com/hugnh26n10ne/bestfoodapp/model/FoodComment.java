package com.hugnh26n10ne.bestfoodapp.model;

public class FoodComment {
    private Integer id;
    private Integer id_food;
    private Integer id_user;
    private String comment;
    private String time_comment;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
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

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public String getTime_comment() {
        return time_comment;
    }

    public void setTime_comment(String time_comment) {
        this.time_comment = time_comment;
    }

    public FoodComment(Integer id, Integer id_food, Integer id_user, String comment, String time_comment) {
        this.id = id;
        this.id_food = id_food;
        this.id_user = id_user;
        this.comment = comment;
        this.time_comment = time_comment;
    }

    public FoodComment() {
    }
}
