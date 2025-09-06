package MethodOverloading;

public class UseAddition {
  public static void main(String[] args) {
    Addition obj=new Addition();

    obj.show("yash", 020);
    obj.show(10,"yash");
    System.out.println("Sum :"+obj.add(2,9));
    System.out.println("Sum: "+obj.add(10,10,10));
    System.out.println("Sum: "+obj.add(101,10,10,10));

    // System.out.println("Sum : "+ obj.add(10.2,10.0));
    // System.out.println("Sum: "+obj.add("good", "morning"));
  }
}
