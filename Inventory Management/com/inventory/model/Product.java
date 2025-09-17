package com.inventory.model;

import java.time.LocalDate;

public class Product {

    private int productId;
    private String name;
    private String category;
    private double price;
    private int stockQuantity;
    private int recorderLevel;
    private String supplierId;
    private LocalDate dateAdded;
    


    // default constructor
    public Product() {
        this.dateAdded = LocalDate.now();
    }

    //Constructor
    public Product(int productId, String name, String category,  double price, int stockQuantity, int recorderLevel, String supplierId ){
        this.productId = productId;
        this.name = name;
        this.stockQuantity = stockQuantity;
        this.price = price;
        this.category = category;
        this.supplierId = supplierId;
        this.dateAdded = LocalDate.now();
        this.recorderLevel = recorderLevel;
    }

    //getters
    public int getProductId(){
        return productId;
    }    

    public String getName(){
        return name;
    }

    public int getStockQuantity(){
        return stockQuantity;
    }

    public double getPrice(){
        return price;
    }

    public String getCategory(){
        return category;
    }

    public String getSupplierId(){
        return supplierId;
    }

    public LocalDate getDateAdded(){
        return dateAdded;
    }

    public int getRecorderLevel(){
        return recorderLevel;
    }

    //setters

    public void setName(String name){
        this.name = name;
    }

    public void setProductId(int productId){
        this.productId = productId;
    }

    public void setStockQuantity(int stockQuantity){
        if(stockQuantity < 0) throw new IllegalArgumentException("Stock cannot be negative");
        this.stockQuantity = stockQuantity;
    }

    public void setPrice(double price){
        if(price < 0) throw new IllegalArgumentException("Price cannot be negative");
        this.price = price;
    }

    public void setCategory(String category){
        this.category = category;
    }

    public void setSupplierId(String supplierId){
        this.supplierId = supplierId;
    }

    public void setRecorderLevel(int recorderLevel){
        this.recorderLevel = recorderLevel;
    }

    //Business methods
    public boolean isLowStock(){
        return this.stockQuantity <= recorderLevel;
    }

    public void addStock(int quantity){
        if(quantity > 0){
            this.stockQuantity += quantity;
        }
        
    }

    public boolean removeStock(int quantity){
        if(quantity > 0 && quantity <= stockQuantity){
            this.stockQuantity -= quantity;
            return true;
        }
        return false;
    }

    @Override
    public String toString(){
        return String.format("Product { ID = %d, Name = '%s', Category = '%s', Price = %.2f, Stock = %d, Reorder = %d, Supplier = '%s' }",
            productId , name, category, price, stockQuantity, recorderLevel, supplierId);
    }


}
