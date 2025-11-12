package java;

public class SoundAnimal extends Sound {
 
    private String nameAnimal;
    private Integer intencity ;
    private Double tone;
    private StringBuilder effect; 
    private String[] patterns;
   public SoundAnimal(int size, double frequency, boolean active, char tipe, float duration, String nameAnimal,
            Integer intencity, Double tone, StringBuilder effect, String[] patterns) {
        super(size, frequency, active, tipe, duration);
        this.nameAnimal = nameAnimal;
        this.intencity = intencity;
        this.tone = tone;
        this.effect = effect;
        this.patterns = patterns;
    }

    // 1 metodo con parametros y con retorno
   @Override
   public double calculateIntencity(double base, double amplication) {
    intencity = (int) base * (int) amplication;
    return intencity;
   }
    // 1 metodo sin parametros y con retorno

   @Override
   public String description() {
    return "the name animal is "+nameAnimal+ "this is useless but have "+ effect +"speal when.";
   }
    // 1 metodo con parametros y con retorno

   @Override
   public int duration(int level) {
    if (level <= 0)
    {
        return 0;
    }
    System.out.println("sound= "+level);
    return duration(level - 1);  
    
   }
    // 1 metodo sin parametros y sin retorno

   @Override
   public void reproduce() {
    System.out.println("the sound "+String.join(", "+patterns)+"is paying");
   }
    // 1 metodo con parametros y sin retorno

   @Override
   public void getVolume(String tipeSound) {
    System.out.println("the "+tipeSound+"have"+tone+"of tone!...");
   }

}
