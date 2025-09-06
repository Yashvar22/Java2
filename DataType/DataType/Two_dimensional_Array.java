package DataType;

public class Two_dimensional_Array {
  public static void main(String[] args) {

    int[][] arr=new int[3][3];
    int[][] mat={
      {1,2,3},
      {4,5,6},
      {7,8,9}
    };

    //System.out.println(mat[1][2]);
    for(int i=0;i<mat.length;i++){
      for(int j=0;j<mat.length;j++){
        System.out.print(mat[i][j]);
      }
      System.out.println();
    }



    char[][] arr1=new char[3][2];
    arr1[0][0]='a';
    arr1[0][1]='b';
    arr1[1][0]='c';
    arr1[1][1]='d';
    arr1[2][0]='e';
    arr1[2][1]='f';
    for(int i=0;i<arr1.length;i++){
      for(int j=0;j<arr1[0].length;j++){
        System.out.print(arr1[i][j]);
      }
      System.out.println();
    }

    //jagged arr-> Array of different length
  } 
}
