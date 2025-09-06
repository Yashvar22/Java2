package Static;

class Data{
  static int a=10;
  static{
    System.out.println("static block executed..: "+a);
  }
  static {
    System.out.println("second static block called");
  }
  public Data(){
    System.out.println("constructer called");
  }
  public static void show(){
    System.out.println("show called");
  }
}
public class UseData {
  public static void main(String[] args) {

    Data.show();
    Data.show();
    Data d2=new Data();
    Data d3=new Data();
  }
}
