package com.inventory;

public class Product{

private final int id;
private int quantity;
private String name;  
private double price;

    public Product(int id,int quantity, String name,double price){
    	if (quantity < 0 ){
        	throw new IllegalArgumentException("negative quantity");
    }

    this.id = id;
    this.quantity = quantity;
    this.name = name;
    setPrice(price);

    }

    public int getId(){
    	return id;
    }

    public int getQuantity(){
    	return quantity;
    }

    public String getName(){
    	return name;
    }
    public double getPrice(){
    	return price;
    }

    public void setPrice(double newPrice){
    	if (newPrice<0){
        	throw new IllegalArgumentException("negative value");
    }
        price = newPrice;
    }
   
    public void addStock(int stockAdd){
    	if (stockAdd <= 0){
        	throw new IllegalArgumentException("invalid value");
    }
        quantity += stockAdd;
    }
   
    public void removeStock(int stockMinus){
     if (stockMinus <= 0){
        throw new IllegalArgumentException("invalid value");
    }
    	if (stockMinus > quantity){
    	throw new IllegalArgumentException("exceeds removal amount");
    }
    quantity -= stockMinus;
    }
}
