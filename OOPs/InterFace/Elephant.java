package InterFace;

public class Elephant implements Animal{

  @Override
  public void makeSound() {
    System.out.println("an elephan makes trumpet sound");
  }

  @Override
  public void eat() {
    System.out.println("Elephants  grasses and leaves");
  }
  
}
