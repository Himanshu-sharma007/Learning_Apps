package com.example.demo.util.designpattern;

interface Saphe1{
	void drow();
}
class circle implements Saphe1{
	public void drow() {
		System.out.println("drow");
	}
}
class Rectangle implements Saphe1{
		public void drow() {
			System.out.println("Rectangle");	
		}	
	}
class ShapeFactory{
	 public static Saphe1 getShape(String shapeType) { 
		if("dow".equalsIgnoreCase(shapeType)) return new circle();
		if("Rectangle".equalsIgnoreCase(shapeType)) return new Rectangle();	
		 return null;}  
}
//Creates objects without specifying the exact class of object that will be created.
public class FactoryDesignImpl {
	   public static void main(String[] args) {
	   Saphe1 result = ShapeFactory.getShape("dow");
	   result.drow();

  }
}