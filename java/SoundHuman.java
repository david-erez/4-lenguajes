package java;
public class SoundHuman extends Sound{
    private String toneVoice;
    private String[] emotions;
    private Boolean talk;
    private Integer age;
    private Double voice;
    
    public SoundHuman(int size, double frequency, boolean active, char tipe, float duration, String toneVoice,
            String[] emotions, Boolean talk, Integer age, Double voice) {
        super(size, frequency, active, tipe, duration);
        this.toneVoice = toneVoice;
        this.emotions = emotions;
        this.talk = talk;
        this.age = age;
        this.voice = voice;
    }
    // 2 metodo con parametros y con retorno

     @Override 
   public double calculateIntencity(double base, double amplication) {
    double intensitySound =  base *  amplication;
    return intensitySound + voice;
   }
    // 2 metodo sin parametros y con retorno

   @Override
   public String description() {
    return "the human is"+String.join(", "+emotions)+"by sound, the human have"+age+"ages";
   }
    // 2 metodo conn parametros y con retorno

   @Override
   public int duration(int level) {
    if (level <= 0)
    {
        return (int) duration;
    }

    System.out.println("sound= "+level);
    return duration(level - 1);   
    
   }
    // 2 metodo sin parametros y sin retorno

   @Override
   public void reproduce() {
    System.out.println("the sound nearby is"+size+" it is paying");
   }
    // 2 metodo sin parametros y sin retorno
   

   @Override
   public void getVolume(String tipeSound) {
    if (talk) {
        System.out.println("the "+tipe+"have a duration by"+toneVoice+"of good");
    }
    
   }


     
}
  
