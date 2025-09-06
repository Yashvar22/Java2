package ArgumentPassing;
import java.util.*;
public class ArgsPassDemo3 {
  public static void main(String[] args) {
    ArrayList<Integer> mylist=new ArrayList<>();
   mylist.add(10);
   mylist.add(20);
   System.out.println("before changing : "+mylist);
   change(mylist);
   System.out.println("after changing: "+mylist);
  }

  public static void change(ArrayList<Integer>mylist){
    mylist=new ArrayList<>();
    mylist.add(30);
    mylist.add(40);
  }
}
