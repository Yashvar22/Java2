public class FinallyException {
  public static void main(String[] args) {
    int[] a = new int[5];
    System.out.println("hello world");
    // try{
    //   System.out.println(a[3]);
    // } catch(Exception e){
    //   System.out.println("exception handled");
    // }
    // finally{
    //   System.out.println("i am finally block, i will execute anyway");
    // }


    // try{
    //   System.out.println(a[8]);
    // } 
    // finally{
    //   System.out.println("i am finally block, i will execute anyway");
    // }
    // System.out.println("bye world");

    try{
       getNumberFromArr(a);
    }
    catch(Exception e){
      System.out.println("catch the exception "+e.getMessage());
    }
    
  }

  static int  getNumberFromArr(int[] a) throws ArithmeticException {
     return a[8];
  }
}
