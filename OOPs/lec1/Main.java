

public class Main {
  public static void main(String[] args) {
    //data of 5 student :{roll no,name,marks}



    Student kunal = new Student();

   //Student rahul=new Student();
       
    System.out.println(kunal.rno);
    System.out.println(kunal.name);
    System.out.println(kunal.marks);
    // kunal.changeName("Yashvardhan");
    // kunal.greeting();


    Student random=new Student(kunal);
    System.out.println(random.name);

    Student random2=new Student();
    System.out.println(random2.name);


    Student one=new Student();
    Student two=one;
    one.name="yashvardhan";
    System.out.println(two.name);
  }

}
  //creat a class
  class Student {
    int rno;
    String name;
    float marks;
    
    //we need a way to add the values of the above  properties bjects by objects
    //we need one word to acess every objects


    void greeting(){
      System.out.println("hello my name is "+ this.name);
    }
    void changeName(String newName){
      name=newName;
      }

    
      Student (Student other){
        this.name=other.name;
        this.rno=other.rno;
        this.marks=other.marks;
      }

      Student(){
        // this.rno=13;
        // this.name="kunal Kushwaha";
        // this.marks=90.0f;

        //this is how you calll construct from another constructor

        //internally: new Student(13,"default Person",100.0f);
        this(13,"default Person",100.0f);

      }
      // student arpit =new Student(17,"arpit",78.8f)
      //here this will replace by arpit

    Student(int rno,String name,float marks){
    this.rno=rno;
    this.name=name;
    this.marks=marks;
    }

  }

