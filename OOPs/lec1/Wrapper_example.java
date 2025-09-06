

public class Wrapper_example {
  public static void main(String[] args) {
    // int a=10;
    // int b=20;
    // Integer num=64;
    
    Integer a=10;
    Integer b=20;

    swap(a,b);
    System.out.println(a + " "+ b);
    final int bonus =2;// ypu cant modified

    final A kunal =new A("kunal kushwaha");
    //you can value
    kunal.name="oher name";

    //when a non primitive is final you can not reassign it.
   // kunal=new A("new object");

   A obj;
   for(int i=0;i<1000000000;i++){
    obj=new A("Random name");
   }
  
  }


  static void swap(Integer a,Integer b){
    Integer temp=a;
    a=b;
    b=temp;
  }
}

class A{
  final int num=10;
  String name;
  public A(String name){

    this.name=name;
  }
  
  @Override
  protected void finalize() throws Throwable {
    System.out.println("object is destroyed");
  }
}
