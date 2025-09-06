package Contructor;

public class Account {
  private int accId;
  private String name;
  private double balance;

  public Account(){
    accId=101;
    name="amit";
    balance=1001;
    System.out.println("Constructor Called");
  }
  //parameterized constructor

  public Account(int id,String n,double bal){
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
