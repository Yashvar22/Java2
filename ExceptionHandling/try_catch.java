import java.io.IOException;

class try_catch{
  public static void main(String[] args) {
    // int[] a=new int[5];
    // System.out.println("hello guys");

    
    // try{
    //    int res=5/0;
    //   System.out.println(a[8]);

     
    // }
    // catch(ArrayIndexOutOfBoundsException exception){
    //   System.out.println("tried to acces the out of bound elemnnt");
    // }catch(ArithmeticException e){
    //   System.out.println(e.getStackTrace());
    //   System.out.println(e.getMessage());
    //   System.out.println(e);
    // }
     
    int[] a=new int[5];
    System.out.println("hello guys");

    System.out.println(a[0]);
     try{
       int res=5/0;
      System.out.println(a[8]);

     
    }
    // catch(ArrayIndexOutOfBoundsException| ArithmeticException| NullPointerException exception){
    //   System.out.println("handling the exception");
    // }
    // catch(RuntimeException e){
    //   System.out.println();
    // }
    catch(Exception e){
      System.out.println("handling the exception");
    }
    System.out.println("bye guys");
  }
}