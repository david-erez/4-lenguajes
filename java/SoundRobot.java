package java;

import java.util.HashMap;

public class SoundRobot extends Sound{
    private String brand;
    private Integer parameters;
    private Boolean on;
    private Double frequencyBase;
    private String tipeConection;
    public SoundRobot(int size, double frequency, boolean active, char tipe, float duration, String brand,
           Integer parameters, Boolean on, Double frequencyBase, String tipeConection) {
        super(size, frequency, active, tipe, duration);
        this.brand = brand;
        this.parameters = parameters;
        this.on = on;
        this.frequencyBase = frequencyBase;
        this.tipeConection = tipeConection;
    }
    //5 metodo con parametros y con retorno

  @Override
   public double calculateIntencity(double base, double amplication) {
    frequency = (int) base * (int) amplication;
    return frequency;
   }
    //5 metodo sin parametros y con retorno

   @Override
   public String description() {
    return "the robot is"+String.join(", "+brand)+"by sound, the robot have"+frequencyBase;
   }
    //5 metodo con parametros y con retorno

   @Override
   public int duration(int level) {
    if (level >= parameters)
    {
        return (int) duration;
    }

    System.out.println("sound= "+level);
    return duration(level - 1);       
   }
    //5 metodo sin parametros y sin retorno

   @Override
   public void reproduce() {
    System.out.println("the sound is ready whit conectio "+tipeConection);
   }
    //5 metodo con parametros y sin retorno

   @Override
   public void getVolume(String tipeSound) {
    if (on) {
        System.out.println("the robot"+tipe+"have a volume by"+brand+"of good");
    }
    
   }

}
