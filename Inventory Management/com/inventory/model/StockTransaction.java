package com.inventory.model;

import java.time.LocalDateTime;

public class StockTransaction {

    private int transactionId;
    private int productId;
    private TransactionType transactionType;
    private int quantity;
    private LocalDateTime transactionDate;
    private String notes;

    public enum TransactionType{
        STOCK_IN, STOCK_OUT, ADJUSTMENT
    }

    public StockTransaction(){
    this.transactionDate = LocalDateTime.now();
    }

    //Constructor
    public StockTransaction(int transactionId, int productId, TransactionType transactionType, int quantity, String notes){
        this.transactionId = transactionId;
        this.productId = productId;
        this.transactionType = transactionType;
        this.quantity = quantity;
        this.notes = notes;
        this.transactionDate = LocalDateTime.now();
    }

    //getters
    public int getTransactionID(){
        return transactionId;
    }

    public  int getProductId(){
        return productId;
    }

    public TransactionType getTransactionType(){
        return transactionType;
    }

    public int getQuantity(){
        return quantity;
    }

    public String getNotes(){
        return notes;
    }

    //setters

    public void setTransactionId(int transactionId){
        this.transactionId = transactionId;
    }

    public void setProductId(int productId){
        this.productId = productId;
    }
    
    public void setTransactionType(TransactionType transactionType){
        this.transactionType = transactionType;
    }

    public void setQuantity(int quantity){
        this.quantity = quantity;
    }

    public void setNotes(String notes){
        this.notes = notes;
    }

    @Override
    public String toString(){
        return String.format("Transaction{ID: %d, Product ID: %d, Type: %s, Quantity: %d, Date: %s, Notes: %s}",
        transactionId, productId, transactionType, quantity, transactionDate.toString(), notes);
    }

}
