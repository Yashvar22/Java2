
public class String_DataType {
  public static void main(String[] args) {
    // String-> Sequence of characters
    

    String address=new String("India");

    //String Literals
     String name="vipul";
     System.out.println(name);


    // Student stu=new Student();
    // stu.name="Yashvardhan";
    // stu.address="India";
    // stu.standard=10;
    // stu.rollNo=20;
    // System.out.println(stu.name);


    String x="Ram";
    String a=new String(x);
    String b=new String(x);


     System.out.println(a==b);// check reference ==

    String c="Ram";
    String d="Ram";
    System.out.println(c==d);
  }
}
