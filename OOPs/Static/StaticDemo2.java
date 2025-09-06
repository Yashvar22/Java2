package Static;

class Emp{
  int age;
  String name;
  //static String company="Amazon";
  private static String company="Amazon";

  public Emp(int a,String n){
    age=a;
    name=n;
  }
  public void  display(){
    System.out.println(" age: "+age+",name: "+name+",comp: "+company);
  }


  public static void showCompany(){
    System.out.println("company name is: "+company);
  }
}
public class StaticDemo2 {
  public static void main(String[] args) {
    Emp.showCompany();
    Emp e=new Emp(21,"amit");
    Emp f=new Emp(20,"aman");
    Emp g=new Emp(17,"yash");
    e.display();
    f.display();
    g.display();
  }
}
