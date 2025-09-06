package Static;

class MyMath{
  public static int add(int a,int b){
    return a+b;
  }
}
public class UseMyMath {
  public static void main(String[] args) {
    //MyMath obj=new MyMath(); --memory consumption
    System.out.println("Sum of 10 and 20 is: "+MyMath.add(10,20));
  }
}
