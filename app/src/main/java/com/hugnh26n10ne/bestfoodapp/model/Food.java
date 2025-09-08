package com.hugnh26n10ne.bestfoodapp.model;

public class Food {
    private Integer id;
    private String name;
    private byte[] image;
    private String intro;
    private String ingredient;
    private String instruments;
    private String recipe;
    private String final_product;


    public Food() {
    }

    public Food(Integer id, String name, byte[] image, String intro, String ingredient, String instruments, String recipe, String final_product) {
        this.id = id;
        this.name = name;
        this.image = image;
        this.intro = intro;
        this.ingredient = ingredient;
        this.instruments = instruments;
        this.recipe = recipe;
        this.final_product = final_product;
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

    public String getIntro() {
        return intro;
    }

    public void setIntro(String intro) {
        this.intro = intro;
    }

    public String getIngredient() {
        return ingredient;
    }

    public void setIngredient(String ingredient) {
        this.ingredient = ingredient;
    }

    public String getInstruments() {
        return instruments;
    }

    public void setInstruments(String instruments) {
        this.instruments = instruments;
    }

    public String getRecipe() {
        return recipe;
    }

    public void setRecipe(String recipe) {
        this.recipe = recipe;
    }

    public String getFinal_product() {
        return final_product;
    }

    public void setFinal_product(String final_product) {
        this.final_product = final_product;
    }
}
