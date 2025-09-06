package Contructor;

public class UseAccount {
  public static void main(String[] args) {
    Account obj=new Account();
    Account obj2=new Account(101,"Yash",7888);
    obj.showAccount();
    obj2.showAccount();
     
  }
}
