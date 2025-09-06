package Basic;
public class Variables_DataType {
  public static void main(String[] args) {
    //integral number
      //byte
      //short
      //int
      //long
     
      byte age1=100;
      short age3=20;
      int age=20;
      long age4=2147483647888l;
      // System.out.println(Byte.MIN_VALUE);
      // System.out.println(Byte.MAX_VALUE);
      // System.out.println(Long.MIN_VALUE);
      // System.out.println(Long.MAX_VALUE);

    //decimal number
       //float
      //double

      float mySalary=1000.111111231112214454664445212f;//7 digit of precesion
      double yourSalaray=1000.1111231121212121;//approx 15 digiti of precesion
      // System.out.println(mySalary);
      // System.out.println(yourSalaray);
      mySalary=105555555555555555555555555555500.11111231121112121121f;
      yourSalaray=10555555555555555555555555555555500.111123111212121f;
      // System.out.println(mySalary);
      // System.out.println(yourSalaray);

      //float range
      float floatMin=Float.MIN_VALUE;
      float floatMax=Float.MAX_VALUE;
      // System.out.println(floatMin);
      // System.out.println(floatMax);


      //Double range
      double  doubleMin=Double.MIN_VALUE;
      double doubleMax=Double.MAX_VALUE;
      // System.out.println(doubleMin);
      // System.out.println(doubleMax);


    //characters
      //char- stores single character of any language

       char initial='A';
        //System.out.println(initial);
      // System.out.println((int) initial);//65(type casting)
      // System.out.println((int)Character.MIN_VALUE);//0
      // System.out.println((int)Character.MAX_VALUE);//65535


      //char heartSymbol = (char) 10084;

      //  char heartSymbol = '\u2764'; // ❤
      //   System.out.println("Heart: " + heartSymbol);

      //   // Hindi character (code point 2309 is अ)
      //   char hindiChar = 2309;
      //   System.out.println("Hindi Character: " + hindiChar); // अ


        //ASCII Value

        // for(int i=0;i<128;i++){
        //   System.out.println((char) i);
        // }
    //boolean
       //boolean

       boolean flag=false;
       System.out.println(flag);

       boolean isEligible=false;
       System.out.println(isEligible);
  }
}
