package Polymorphism;

public class UseBinding {
  public static void main(String[] args) {
    Parent p=new Parent();
    p.show1();// call parent show
    p.display1();// call parent display

    p=new Child();
    p.show1();// call parent show
    p.display1();// call child display
  }
}
