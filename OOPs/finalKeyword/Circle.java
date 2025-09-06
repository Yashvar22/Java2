package finalKeyword;

public class Circle {
  private int rd;
  private final double pi;// non final instance variable

  public Circle(){
    pi=3.14;
    //rd=r;
  }
  
  public void show(){
    //++pi;
    System.out.println("Radius: "+rd);
    System.out.println("pi: "+pi);
  }
}
