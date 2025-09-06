package MethodOverloading;

public class Addition {

  ///\ by changing data types of parameter
  public int add(int a,int b){
    int c=a+b;
    return c;
  }

  //by changing number of parameter
  public int add(int a,int b,int c){
    int s=a+b+c;
    return s;
  }
  public int add(int a,int b,int c,int d){
    int k=a+b+c+d;
    return k;
  }



  public double add(double a,double b){
    double k;
    k=a+b;
    return k;
  }

  public String add(String s1,String s2){
  String s3;
  s3=s1+s2;
  return s3;
  }


  //by changing order of parameter
  public void show(int age,String name){
    System.out.println("age: "+age);
    System.out.println("name: "+name);
  }

  public void show(String name,int age){

    System.out.println("name: "+name);
    System.out.println("age: "+age);
  }

}
