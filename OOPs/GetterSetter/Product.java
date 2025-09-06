package GetterSetter;

public class Product {
  private int id;
  private String name;
  private double price;

  // public void setId(int i){
  //   if(i<0){
  //     System.out.println("id cant be zero");
  //     return;
  //   }
  //   id=i;
  // }
  // public void setPrice(double p){
  //   price=p;
  // }

  public Product(int i,String n,double p){
    id=i;
    name=n;
    price=p;
  }
  public void setName(String s){
    name=s;
  }

  public int getId(){
    return id;
  }
  public String getName(){
    return name;

  }
  public double getPrice(){
    return price;
  }
}
