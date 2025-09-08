package com.hugnh26n10ne.bestfoodapp.model;

public class NotifyToUser {
    private Integer id_notify;
    private Integer id_user;

    public NotifyToUser() {
    }

    public NotifyToUser(Integer id_notify, Integer id_user) {
        this.id_notify = id_notify;
        this.id_user = id_user;
    }

    public Integer getId_notify() {
        return id_notify;
    }

    public void setId_notify(Integer id_notify) {
        this.id_notify = id_notify;
    }

    public Integer getId_user() {
        return id_user;
    }

    public void setId_user(Integer id_user) {
        this.id_user = id_user;
    }
}
