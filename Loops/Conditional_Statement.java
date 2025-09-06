package Loops;
public class Conditional_Statement {
  public static void main(String[] args) {
    //relation operators->comaore two values and retuen a boolean result
    //>,<,>=,<=,==,!=
      // int a=1;
      // int b=2;
    
      // char a='z';
      // char b='a';
      // boolean c=a>=b;
      // System.out.println(c);

      // String str1="Poll";
      // String str2="Poll";
      // String str3=new String("Poll");
      // System.out.println(str3==str2);//false

//************************************************************************* */
    //logical operators
     // && logical and -> both condition true
     // || logical or -> only one condtion true be a true
     // ! logical not -> 

     // exam - 100->33 and age->18

    //  int ramMarks=33;
    //  int age=30;
    //  System.out.println(ramMarks>=33  && age<=18);//false


    //  String name="Ram";
    //  int exp=2;
    //  boolean tier1=true;

    //  boolean cond1=exp>=5;
    //  System.out.println(tier1 || cond1);//true


    //  System.out.println(!(2<3));

  /**********************************************************************************/

    //conditional statement 
    
    // int age=20;

    // if(age>=20){
    //   System.out.println("you are adult");
    // }
    // else{
    //   System.out.println("you are child");
    // }
   

    int age=50;
    int marks=34;
    //con-> 33/100 age=20

    if( age <=20 && marks >=33){
      System.out.println("Congrats");
    }
    else{
      System.out.println("better luck next time");
    }

    int mark=75;
    //marks>=90 A;
    //marks>=75 B
    //marks>=60 C;
    //marks <60 D
    if(mark>=90){
      System.out.println("grade A");
    }
    else if(marks>=75){
      System.out.println("Grade B");
    
    }
    else if(marks >=60){
      System.out.println("Grade C");
    }
    System.out.println("Grade D");



    // Swith Case-> use byte,int, char, int, string

    int day=3;
    switch(day){
      case 1:{
      System.out.println("Monday");
      break;
    }
      case 2:{
      System.out.println("Tuesday");
       break;
    }
      case 3:{
      System.out.println("Wednesday");
       break;
    }
      case 4:{
      System.out.println("Thursday");
       break;
    }
      case 5:{
      System.out.println("Friday");
       break;
    }
      case 6:{
      System.out.println("Saturday");
       break;
    }
      case 7:{
      System.out.println("sunday");
       break;
     }
     default :{
      System.out.println("Not a day");
     }
  }
}
}