package com.hugnh26n10ne.bestfoodapp.image;

public class Photo {

    private int resourceId;
    private String title;
    private String rating;
    private String ratingPoint;

    public Photo() {
    }

    public Photo(int resourceId, String title, String rating, String ratingPoint) {
        this.resourceId = resourceId;
        this.title = title;
        this.rating = rating;
        this.ratingPoint = ratingPoint;
    }

    public int getResourceId() {
        return resourceId;
    }

    public void setResourceId(int resourceId) {
        this.resourceId = resourceId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getRating() {
        return rating;
    }

    public void setRating(String rating) {
        this.rating = rating;
    }

    public String getRatingPoint() {
        return ratingPoint;
    }

    public void setRatingPoint(String ratingPoint) {
        this.ratingPoint = ratingPoint;
    }
}
