package THIS;

public class Box {
  private int length,breadth,height;
  public Box(int length,int breadth,int height){
    this.length=length;
    this.breadth=breadth;
    this.height=height;
    
  }
  public Box(int side){
    this(side,side,side);
    // length=side;
    // breadth=side;
    // height=side;
  }
  
  public Box(){
    
    this(0,0,0);
     //System.out.println("hello");
  }

  public void show(){
    System.out.println("len: "+length+",breadth: "+breadth+",height: "+height);
  }
}
