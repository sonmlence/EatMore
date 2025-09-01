package com.example.pizza;

public class Food {
    private int imageRes;
    private String name;
    private String price;

    public Food(int imageRes, String name, String price) {
        this.imageRes = imageRes;
        this.name = name;
        this.price = price;
    }

    public int getImageRes() {
        return imageRes;
    }

    public String getName() {
        return name;
    }

    public String getPrice() {
        return price;
    }
}
