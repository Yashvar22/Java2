package ClassAndObject;

public class test {
  public static void main(String[] args) {
  
    Car car=new Car();
    car.color="blue";
    car.speed=50;
    car.brand="tata";
    car.year=2024;
    car.model="safari";
    car.accelerator(1);
    System.out.println(car.speed);

  }
}
