package com.inventory.model;

public class Supplier {

    private int supplierId;
    private String name;
    private String contactPerson;
    private String address;
    private String email;
    private String phoneNumber;

    //Constructor

    public Supplier(){
    }

    public Supplier(int supplierId, String name, String contactPerson, String address, String email, String phoneNumber){
        this.supplierId = supplierId;
        this.name = name;
        this.contactPerson = contactPerson;
        this.address = address;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }

    //getters
    public int getSupplierId(){
        return supplierId;
    }

    public String getName(){
        return name;
    }

    public String getContactPerson(){
        return contactPerson;
    }

    public String getAddress(){
        return address;
    }

    public String getEmail(){
        return email;
    }

    public String getPhoneNumber(){
        return phoneNumber;
    }

    //setters
    public void setContactPerson(String contactPerson){
        this.contactPerson = contactPerson;
    }

    public void setAddress(String address){
        this.address = address;
    }
    
    public void setEmail(String email){
        this.email = email;
    }

    public void setPhoneNumber(String phoneNumber){
        this.phoneNumber = phoneNumber;
    }

    public String toString(){
        return String.format("Supplier { ID = %d, Name = %s, Contact Person =  %s, Address = %s, Email = %s, Phone = %s}",
        supplierId, name, contactPerson, address, email, phoneNumber);
    }

}
