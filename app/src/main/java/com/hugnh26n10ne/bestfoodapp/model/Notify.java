package com.hugnh26n10ne.bestfoodapp.model;

public class Notify {
    private Integer id;
    private String title;
    private String content;
    private String date_make;

    public Notify() {
    }

    public Notify(Integer id, String title, String content, String date_make) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.date_make = date_make;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getDate_make() {
        return date_make;
    }

    public void setDate_make(String date_make) {
        this.date_make = date_make;
    }
}
