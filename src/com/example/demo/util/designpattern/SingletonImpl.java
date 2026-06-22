package com.example.demo.util.designpattern;

class Singleton {
  private static Singleton instance;

    private Singleton() {}

    public static Singleton getInstance() {
        if (instance == null) {
            instance = new Singleton();
        }
        return instance;
    }
}

public class SingletonImpl {
    public static void main(String[] args) {
    	//Ensures that a class has only one instance and provides a global access point to it.
    	Singleton s1 = Singleton.getInstance();
    	Singleton s2 = Singleton.getInstance();
        System.out.println(s1 == s2); // true     
    }
    
}
