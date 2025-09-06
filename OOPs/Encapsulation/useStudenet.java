package Encapsulation;

public class useStudenet {
  public static void main(String[] args) {
    student s=new student();
    s.setStudent(101,"yash", 90.0);
    s.showStudent();

    student p=new student();
    p.setStudent(102,"anchal", 98.0);
    p.showStudent();
  }
}
