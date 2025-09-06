package Basic;
public class Type_Conversion {
  public static void main(String[] args) {

    //automatically convert
    //badi chech mai chota rkh sakte hai
    int a=10;//4 byte
    int b=a;//8 byte
    float c=a;//4 byte
    double d=a;
    System.out.println(a);
    System.out.println(b);
    System.out.println(c);


    // kuch data loss ho rh hai decimal part wala
    float f=1.7f;
    int g=(int)f;
    System.out.println(g);


    //Implicit Conversion
    byte byteValue=10;//1 byte= 8bits
    short shortValue=byteValue;//2 byte
    int intValue=shortValue;//4 byte
    long longValue=intValue;// 8 byte
    float floatValue=longValue;// 4 byte
    double doubleVlaue=floatValue;// 8 byte

    System.out.println("int: "+intValue); // widening convesion && implicit converion
    System.out.println("long: "+ longValue);
    System.out.println("float "+floatValue);
    System.out.println("double: "+ doubleVlaue);

    char charVal='A';
    int intValueChar=charVal;//widening conversion from char to int
    System.out.println(charVal);
    System.out.println(intValueChar);



    //Explicit Conversion
    double doubleVal=123.456;
    float floatVal=(float) doubleVal;//Narrowing conversion from double to float
    long longVal=(long) floatVal;;//Narrowing conversion from float to long
    int intVal=(int) longVal;;//Narrowing conversion from long to int

    System.out.println(doubleVal);
    System.out.println(floatVal);
    System.out.println(longVal);
    System.out.println(intVal);

    
    long A =Long.MAX_VALUE;//0111111 1111111 1111111 1111111 1111111 1111111 1111111 1111111 1111111 1111111
    System.out.println(A);
    int B=(int)A;//1111111 1111111 1111111 1111111 1111111
    System.out.println(B);//-1


    System.out.println(Integer.toBinaryString(3));
    System.out.println(Long.toBinaryString(Long.MAX_VALUE));

  }
}
