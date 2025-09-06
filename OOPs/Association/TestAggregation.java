package Association;

class MusicPlayer{
  String name;
  public MusicPlayer(String name){
    this.name=name;

  }

  public void start(){
    System.out.println("Music Player started...");
  }

  public void stop(){
    System.out.println("Music player stop");
  }
}

class Car{
   private String name;
   private MusicPlayer player;
   public Car(String name,MusicPlayer player){
    this.name=name;
    this.player=player;
   }

   public String getName(){
    return name;
   }

   public void startPlayer(){
    player.start();
   }

   public void stopPlayer(){
    player.stop();
   }
}
public class TestAggregation {
  public static void main(String[] args) {
    MusicPlayer  player=new MusicPlayer("sony");
    Car breeza=new Car("breeza",player);
    System.out.println("car is: "+breeza.getName());
    breeza.startPlayer();
    breeza.stopPlayer();
    
  }
}
