package com.singletable;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("ELECTRONICS")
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
        return "Electronics [id=" + getId()
                + ", name=" + getName()
                + ", price=" + getPrice()
                + ", warrantyYears=" + warrantyYears + "]";
    }
}