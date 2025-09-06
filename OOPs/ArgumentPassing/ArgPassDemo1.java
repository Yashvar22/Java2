package ArgumentPassing;


class myMath{
  public void add(int a,int b){//formal argument/parameter
    int c=a+b;
    System.out.println("Sum: "+c);
  }
}
public class ArgPassDemo1 {
  public static void main(String[] args) {
    myMath obj=new myMath();
    int x=10,y=20;
    obj.add(x,y);//argument passing->actual
  }
}
