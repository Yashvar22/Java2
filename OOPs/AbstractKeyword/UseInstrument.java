package AbstractKeyword;

import javax.sound.midi.Instrument;

public class UseInstrument { // runtime polymorphism follows 
  public static void main(String[] args) {
    Intrument In;
    In=new Guitar();
    In.sound();

    In=new Voilin();
    In.sound();
  }
}
