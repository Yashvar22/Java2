package Loops;

public class Paatern {
  public static void main(String[] args) {
    /*
     * ques 1
     * 1
     * 10
     * 100
     * 1000
     * 10000
     * 100000
     */
    
    // for(int i=1,j=1;j<=6;i=i*10,j++){
    //   System.out.println(i);
    // }

    /*
     * ques prin table of 7
     */

    //  for(int i=0;i<=10;i++){
    //   System.out.println(i +" * 7 = " + i*7);
    //  }

     /*sum of first 10 natural no */
     //int sum=0;
    //  int i=1;
    //  while(i<=10){
    //   sum=sum+i;
    //   i++;
    //  }
    //  System.out.println(sum);

     /* ques count number of digits */
     //445455455

    //  int n=445664663;
    //  int res=0;
    //  while(n>0){
    //   n=n/10;
    //   res++;
    //  }
    // System.out.println(res);

    /*ques-> fatorial of number */
    //6! = 6*5*4*3*2*1

    // int n=6;
    // int res1=1;
    // while(n>0){
    //   res1=res1*n;
    //   n--;
    // }

/*+++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++ */
    // int res=0;
    // for(int i=0;i<10;i++){
    //   for(int j=0;j<10;j++){
    //     res++;
    //   }
    
    // }
    // System.out.println(res);

  // *
  // **
  // ***
  // ****
  // *****
  // ******
  // *******
  int n=6;
  for(int i=0;i<n;i++){
    for(int j=0;j<=i;j++){
      System.out.print("*");
    }
    System.out.println();
  }
  }
}
