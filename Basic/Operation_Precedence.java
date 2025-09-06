package Basic;
public class Operation_Precedence {
  public static void main(String[] args) {
    //Airthmatic 

    // int a=10,b=5;
    // int res=a/b+3*2-1;//same precedence so check asssociativity Left to right
    // System.out.println(res);


    // compound assignment operator->work on implicit 
    // int a=10;
    //  a*=3;//+,-,*,/,%
    // System.out.println(a);

    // byte x=10;
    // x=(byte) (x+5);
    // x+=5;
    // System.out.println(x);
    

    //incremet operator ,decrement operator
    int a=1;
   // int b=a++;//use value first and increment later
     //int b=++b;// use later and first increment
     //int b=a++ +a;//1+2
     int b=++a +a;//2+2  
    System.out.println(b);

    int c=1;
    int d=c+ ++c;//1+2
    System.out.println(d);

    System.out.println(c++ +c);//1+2
    
    System.out.println(c++ + --c);//1+1=2

  }
}
