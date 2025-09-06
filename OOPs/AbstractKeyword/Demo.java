package AbstractKeyword;

class A{

  //1.static methods
  // public static void show(){
  //   System.out.println("in show of A");
  // }

  //2.constructor
  // public abstract A();

  //3 private
  // private abstract void show();

  //4 final
  //  final abstarct void show();
}

class B extends A{
  // public static void show(){
  //   System.out.println("in show of B");
  // }
}
public class Demo {
  public static void main(String[] args) {
    // A ref =new B();
    // ref.show();
  }
}
