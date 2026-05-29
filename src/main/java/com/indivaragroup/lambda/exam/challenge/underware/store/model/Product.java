package com.indivaragroup.lambda.exam.challenge.underware.store.model;

public class Product {
    private String name;
    private String category;
    private Integer price;
    private String size;
    private boolean isTrending;

    public Product(String name, String category, Integer price, String size, boolean isTrending) {
        this.name = name;
        this.category = category;
        this.price = price;
        this.size = size;
        this.isTrending = isTrending;
    }

    public String getName() { return name; }
    public String getCategory() { return category; }
    public Integer getPrice(){ return price;}
    public String getSize() { return size; }
    public boolean isTrending() { return isTrending; }
}
