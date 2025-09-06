package DataType;

public class Maxelement {
  public static void main(String[] args) {
    int[] arr=new int[5];
    arr[0]=2;
    arr[1]=4322;
    arr[3]=-32;
    arr[4]=22;
    int res=Integer.MIN_VALUE;
    for(int i:arr){
      if(i>res){
        res=i;
      }
    }
    System.out.println(res);
  }
}
