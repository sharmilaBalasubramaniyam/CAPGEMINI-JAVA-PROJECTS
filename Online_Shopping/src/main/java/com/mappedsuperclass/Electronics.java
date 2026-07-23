package com.mappedsuperclass;


import jakarta.persistence.Entity;

@Entity
public class Electronics extends Product {

    private int warrantyYears;

    public Electronics() {
        super();
    }

    public Electronics(int id, String name, double price, int warrantyYears) {
        super(id, name, price);
        this.warrantyYears = warrantyYears;
    }

    public int getWarrantyYears() {
        return warrantyYears;
    }

    public void setWarrantyYears(int warrantyYears) {
        this.warrantyYears = warrantyYears;
    }

    @Override
    public String toString() {
        return "Electronics [Id=" + getId()
                + ", Name=" + getName()
                + ", Price=" + getPrice()
                + ", Warranty Years=" + warrantyYears + "]";
    }
}