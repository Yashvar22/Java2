package Static;

import java.util.Scanner;

public class Acc {
  private int accId;
  private String name;
  private double balance;

  private static double rateOfInt;

  static{
    System.out.println("Enter rate of Interest: ");
    Scanner kb=new Scanner(System.in);
    rateOfInt=kb.nextDouble();
  }

  public Acc(){
    accId=101;
    name="amit";
    balance=1001;
    System.out.println("Constructor Called");
  }
  //parameterized constructor

  public Acc(int id,String n,double bal){
    accId=id;
    name=n;
    balance=bal;
    System.out.println("Constructor Called");
  }
  public void showAccount(){
    System.out.println("id "+accId);
    System.out.println("Name : "+name);
    System.out.println("balance: "+balance);
  }
}
