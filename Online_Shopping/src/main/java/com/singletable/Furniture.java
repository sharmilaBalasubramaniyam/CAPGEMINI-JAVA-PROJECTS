package com.singletable;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("FURNITURE")
public class Furniture extends Product {

    private String material;

    public Furniture() {
        super();
    }

    public Furniture(int id, String name, double price, String material) {
        super(id, name, price);
        this.material = material;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    @Override
    public String toString() {
        return "Furniture [id=" + getId()
                + ", name=" + getName()
                + ", price=" + getPrice()
                + ", material=" + material + "]";
    }
}