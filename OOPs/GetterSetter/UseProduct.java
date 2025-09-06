package GetterSetter;

public class UseProduct {
  public static void main(String[] args) {
    Product p=new Product(101,"maggie",35.0);
    // p.setId(-101);
    
    // p.setPrice(35.0);

    System.out.println("Product id: "+p.getId());
    System.out.println("Product name: "+p.getName());
    System.out.println("product Price: "+p.getPrice());

     p.setName(" atta maggie");

    System.out.println("Product id: "+p.getId());
    System.out.println("Product name: "+p.getName());
    System.out.println("product Price: "+p.getPrice());
  }
}
