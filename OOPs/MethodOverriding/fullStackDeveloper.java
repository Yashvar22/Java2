package MethodOverriding;

public class fullStackDeveloper extends frontEndDeveloper {
  public void myskills(){
    System.out.println("i am fullstack developer");
    super.myskills();
    System.out.println("i know backed part using Node,mongo,express  ");
  }
}
