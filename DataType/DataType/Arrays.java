package DataType;
class Arrays{
  public static void main(String[] args) {
    //array declaration->collection of similar datatype
    // syntax
    //type[] variableName;
    int[] arr=new int[20];
    arr[3]=43;
    arr[7]=89;
    //System.out.println(arr[0]);
    for(int i=0;i<arr.length;i++){
      System.out.println(arr[i]);
    }
    
   int[] arr1={1,2,3,4};
   //System.out.println(arr1);//[I@2c7b84de
   for(int i=0;i<arr1.length;i++){
    System.out.println(arr1[i]);
   }

   //for each loop
   for(int i:arr1){
    System.out.println(i);
   }

   //ques-search an element in array
   int[] arr3={1,4,2,55,7,-2};
   int target=55;
   for(int i:arr3){
    if(i==target){
      System.out.println("found");
    }
   }
  }
}