package java;

import java.util.ArrayList;

public class SoundInstrument extends Sound{
    String nameInstrument;
    ArrayList<String> notes = new ArrayList<>();
    Boolean tune;
    Character category;
    Float volume;
    public SoundInstrument(int size, double frequency, boolean active, char tipe, float duration, String nameInstrument,
            ArrayList<String> notes, Boolean tune, Character category, Float volume) {
        super(size, frequency, active, tipe, duration);
        this.nameInstrument = nameInstrument;
        this.notes = notes;
        this.tune = tune;
        this.category = category;
        this.volume = volume;
    }
    //4 metodo conn parametros y con retorno

      @Override
   public double calculateIntencity(double base, double amplication) {
    double intensitySound =  base *  amplication;
    return intensitySound + volume;
   }
    //4 metodo sin parametros y con retorno

   @Override
   public String description() {
    return "the instrument is"+nameInstrument+"by sound, the instrument touch in "+String.join(", "+notes)+" notes";
   }
    //4 metodo conn parametros y con retorno

   @Override
   public int duration(int level) {
    if (level <= 0)
    {
        return (int) duration;
    }

    System.out.println("sound= "+level);
    return duration(level - 1);   
    
   }
    //4 metodo sin parametros y sin retorno

   @Override
   public void reproduce() {
    System.out.println("the instrument"+nameInstrument+" does tatatatataata");
   }
    //4 metodo con parametros y con retorno

   @Override
   public void getVolume(String tipeSound) {
    if (tune) {
        System.out.println("the "+nameInstrument+"have a duration by"+category+"of good!...");
    }
    
   }

}