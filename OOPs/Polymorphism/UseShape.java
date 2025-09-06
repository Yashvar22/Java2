package Polymorphism;

public class UseShape {
  public static void main(String[] args) {
    Shape obj=new Shape();
    obj.area('A');
    obj.area(10.0);
    obj.area(5,7);
  }
}
