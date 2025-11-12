package java;
public class SoundAtmosphere extends Sound{
    private String plase;
    private StringBuilder description = new StringBuilder();
    private Boolean natural;
    private Double intensitySound;
    private String[] soundsNearby;

        public SoundAtmosphere(int size, double frequency, boolean active, char tipe, float duration, String plase,
            StringBuilder description, Boolean natural, Double intensitySound, String[] soundsNearby) {
        super(size, frequency, active, tipe, duration);
        this.plase = plase;
        this.description = description;
        this.natural = natural;
        this.intensitySound = intensitySound;
        this.soundsNearby = soundsNearby;
    }
    //  3metodo con parametros y con retorno
    
    @Override
   public double calculateIntencity(double base, double amplication) {
    intensitySound =  base *  amplication;
    return intensitySound;
   }
    // 3 metodo sin parametros y con retorno

   @Override
   public String description() {
    return "the place where it is "+ plase+"basides"+description;
   }
    // 3 metodo con parametros y con retorno

   @Override
   public int duration(int level) {
    if (level <= 0)
    {
        return 0;
    }

    System.out.println("sound= "+level);
    return duration(level - 1);   
    
   }
    // 3 metodo sin parametros y sin retorno

   @Override
   public void reproduce() {
    System.out.println("the sound nearby is"+String.join(", "+soundsNearby)+" it is paying");
   }
   // 3 metodo con parametros y sin retorno
   @Override
   public void getVolume(String tipeSound) {
    if (natural) {
        System.out.println("the "+tipeSound+"have"+tipe+"of tone");
    }
    
   }


     
}