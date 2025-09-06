
public class String_Methods {
  public static void main(String[] args) {
    String name="Akshit Sharma";

    //length() && charAt()
    int length=name.length();
   char ch= name.charAt(11);
    System.out.println(ch);
    String name2="Akshit sharma";
    //equals()
   System.out.println(name.equals(name2));
   System.out.println(name.equalsIgnoreCase(name2));
   

   //compareTO()-
   String str1="remote";
   String str2="car";
   System.out.println('r'+0);
   System.out.println('c'+0);
   int i=str1.compareTo(str2);//114-99


   System.out.println(i);


   //substring()
   String nam="Amar Panchal";
   String sub=nam.substring(4);
   String newSub=nam.substring(5,8);
   System.out.println(newSub);
   System.out.println(sub);

   //toUpperCase(),toLowerCase(),trim()
   String Name="Yash vardhan singh";
   System.out.println(Name.toUpperCase());//new String
   System.out.println(Name.trim());
   
    //replace()
    String newName=Name.replace("singh","shukla");
    System.out.println(newName);

    //contains()
    System.out.println(Name.contains("Y"));
    System.out.println(Name.contains("Yash"));
    System.out.println(Name.contains("ver"));

  //startsWith()  endsWith()
  System.out.println(Name.startsWith("yash"));
  System.out.println(Name.endsWith("ingh"));

   String str=" ";
  System.out.println(str.isEmpty());//false
  System.out.println(str.isBlank());
  int i2=name.lastIndexOf("a");
  System.out.println(i2);//12

  System.out.println(Name.indexOf("a",5));

  int A=10;
  System.out.println(String.valueOf(A));

  String formattedString = String.format("My name is %s  and I am %d years          old.","Yash",26);
  System.out.println(formattedString);

  //substring() vs subsequence();
  String namE="Aman Panchal";
  System.out.println(namE.substring(2,8));
  System.out.println(namE.subSequence(2, 8));  // an Pan// arp is subsequence 


  }
}
