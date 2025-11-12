package java;

public abstract class Sound 
    {
//5 variables publicas
    public int size;
    public double frequency;
    public boolean active;
    public char tipe;
    public float duration;
// 5 variables privadas
private int intencityBase= 340;
private String nombreSound= "cartastisis";
private boolean activeSound = false; 
private char levelRepresentation= 'Z';
private  Short leveSound = 100;
    public Sound(int size, double frequency, boolean active, char tipe, float duration)
    {
        this.size = size;
        this.frequency = frequency;
        this.active = active;
        this.tipe = tipe;
        this.duration = duration;
    }

// 5 metodos abstracto
    public abstract void reproduce();
    public abstract int duration(int level);
    public abstract String description();
    public abstract  double calculateIntencity(double base, double amplication);
    public abstract void getVolume(String tipeSound);
//5 metodos privados
    private double calculatePower()
    {
        return (frequency * intencityBase) / 10.5;
    }
    private boolean isAudible()
    {
        return frequency >= 20 && frequency <= 20000;
    }
    private void adjustSoundLevel()
    {
        if (intencityBase > 300) {
            leveSound = (short) (leveSound + 10);
        } else {
            leveSound = (short) (leveSound - 5);
        }
    }
    private void activateSound()
    {
        if (!activeSound) {
            activeSound = true;
            System.out.println("the sound '" + nombreSound + "' is now active.");
        }
    }
    private void showSoundLevel()
    {
        System.out.println("Sound Level " + levelRepresentation + leveSound + " dB");
    }

    }