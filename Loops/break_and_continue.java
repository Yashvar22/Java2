package Loops;

public class break_and_continue {
  public static void main(String[] args) {
    // int i=1;
    // while(i<=10){
    //   System.out.println(i);
    //   if(i==5){
    //     break;
    //   }
    //   System.out.println(i);
    //   i++;
    // }
    // System.out.println("hello");


    /*+++++++++++++++++++++ */
    /*Continue */

    int a=1;
    while (a<=10) {
      if(a==5){
        a++;
        continue;
      }
      System.out.println(a);
      a++;
    }
  }
}
