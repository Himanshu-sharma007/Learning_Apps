package com.example.demo.util.designpattern;
// Prototype Interface
interface Prototype {
    Prototype clone();
}

// Concrete Class
class Shape implements Prototype {
    private String type;

    public Shape(String type) {
        this.type = type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getType() {
        return type;
    }

    @Override
    public Prototype clone() {
        return new Shape(this.type); // Clone by creating a new instance
    }

    @Override
    public String toString() {
        return "Shape: " + type;
    }
}

// Main Class
public class PrototypeImpl {
    public static void main(String[] args) {
        // Original object
        Shape original = new Shape("Circle");

        // Cloned object
        Shape cloned = (Shape) original.clone();

        System.out.println("Original: " + original);
        System.out.println("Cloned: " + cloned);

        // Modify the cloned object
        cloned.setType("Square");
        System.out.println("After modification:");
        System.out.println("Original: " + original);
        System.out.println("Cloned: " + cloned);
    }
}
