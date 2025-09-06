package ArgumentPassing;

public class ArgPassDemo2 {
  public static void main(String[] args) {
    int x=10,y=20;
    System.out.println("before increment x="+x+", y="+y);
    increment(x,y);
    System.out.println("after increment awx="+x+", y="+y);
  }
  public static void increment(int a,int b){//formal argument
     a=a+5;
     b=b+5;
  }
}
