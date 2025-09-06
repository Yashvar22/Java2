package Polymorphism;

import Encapsulation.student;

public class Shape {
  public void area(double radius){
    double ar=Math.PI*Math.pow(radius,2);
    System.out.println("area of circle: "+radius);
  }
  public void area(int side){
    int ar=side*side;
    System.out.println("Area of square: "+ar);
  }
  public void area(int len,int breadth){
    int ar=len*breadth;
    System.out.println("Area of rectangle: "+ar);
  }

}
